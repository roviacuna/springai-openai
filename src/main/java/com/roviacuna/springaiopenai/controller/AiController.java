package com.roviacuna.springaiopenai.controller;

import com.roviacuna.springaiopenai.dto.AnswerResponse;
import com.roviacuna.springaiopenai.dto.QuestionRequest;
import com.roviacuna.springaiopenai.service.AiService;
import org.springframework.web.bind.annotation.*;

@RestController
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/greeting")
    public String greeting(@RequestParam(defaultValue = "Román") String name) {
        return aiService.greeting(name);
    }

    @PostMapping("/chat")
    public String chat(@RequestBody String request) {
        return aiService.chat(request);
    }

    @PostMapping("/chat-expert")
    public String chatExpertSpring(@RequestBody String request) {
        return aiService.chatExpertSpring(request);
    }

    @PostMapping("/chat-structured")
    public AnswerResponse chatStructured(@RequestBody QuestionRequest questionRequest) {
        return aiService.getResponse(questionRequest);
    }

    @PostMapping("/translate")
    public AnswerResponse translate(@RequestBody QuestionRequest text, @RequestParam String to) {
        return aiService.translate(text, to);
    }

}