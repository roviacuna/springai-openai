# Spring AI + OpenAI — REST API

A small Spring Boot service that exposes LLM capabilities over REST using
[Spring AI](https://spring.io/projects/spring-ai). Built as a hands-on exploration of how
to integrate language models into a conventional Java backend: dependency injection,
service layer, DTOs and HTTP contracts — no notebooks, no Python glue.

## What it demonstrates

- Wiring `ChatClient` into a Spring service through constructor injection
- Shaping model behaviour with system prompts (role constraints, output format, language)
- Separating transport (`@RestController`) from AI logic (`AiService`) behind an interface
- Treating user input as *content*, not as instructions — a basic prompt-injection guard
  in the translation endpoint
- Externalised configuration: API key read from the environment, never from source

## Stack

|                |                        |
|----------------|------------------------|
| Java           | 25                     |
| Spring Boot    | 4.2.0                  |
| Spring AI      | 2.1.0                  |
| Model provider | OpenAI (Responses API) |
| Build          | Maven                  |

## Endpoints

| Method | Path               | Body / Params              | Description                                                   |
|--------|--------------------|----------------------------|---------------------------------------------------------------|
| `GET`  | `/greeting`        | `?name=`                   | Minimal smoke test — verifies the model connection end to end |
| `POST` | `/chat`            | raw text                   | Open conversation, no system prompt                           |
| `POST` | `/chat-expert`     | raw text                   | Answers constrained to Java and Spring topics                 |
| `POST` | `/chat-structured` | `{"text": "..."}`          | Same constraint, request and response as JSON DTOs            |
| `POST` | `/translate`       | `{"text": "..."}` + `?to=` | Translation. Supported: `en`, `es`, `fr`, `de`, `pt`, `it`    |

### Example

```bash
curl -X POST "http://localhost:8080/translate?to=fr" \
  -H "Content-Type: application/json" \
  -d '{"text": "El servicio arranca en el puerto 8080."}'
```

```json
{
  "answer": "Le service démarre sur le port 8080."
}
```

## Running it

**Prerequisites:** JDK 25, Maven 3.9+, and an OpenAI API key.

```bash
git clone https://github.com/roviacuna/springai-openai.git
cd springai-openai

cp .env.example .env
# edit .env and paste your own key

./mvnw spring-boot:run
```

The service starts on `http://localhost:8080`.

> Calls to the OpenAI API are billed per use. Keep an eye on usage while experimenting.

Tests run without a key — the test context uses a placeholder defined in
`src/test/resources/application.properties`:

```bash
./mvnw test
```

## Configuration

Set in `src/main/resources/application.properties`:

| Property                                                     | Purpose                                                 |
|--------------------------------------------------------------|---------------------------------------------------------|
| `spring.ai.openai.api-key`                                   | Resolved from the `OPENAI_API_KEY` environment variable |
| `spring.ai.openai.chat.api`                                  | Selects the Responses API                               |
| `spring.ai.openai.responses.model`                           | Model used for every call                               |
| `spring.ai.openai.responses.max-output-tokens`               | Caps response length and cost                           |
| `spring.ai.openai.responses.hosted-tools.web-search.enabled` | Allows the model to use hosted web search               |

## Roadmap

- [ ] Real structured output via `.entity(...)` instead of wrapping free text in a DTO
- [ ] `@RestControllerAdvice` for API failures: rate limits, timeouts, refusals
- [ ] Retry with backoff on transient provider errors
- [ ] `@WebMvcTest` coverage with a mocked `AiService`
- [ ] Streaming responses (`.stream()`) for long answers

## License

MIT