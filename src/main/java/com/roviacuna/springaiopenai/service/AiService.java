package com.roviacuna.springaiopenai.service;

import com.roviacuna.springaiopenai.dto.AnswerResponse;
import com.roviacuna.springaiopenai.dto.QuestionRequest;

public interface AiService {

    String greeting(String name);

    String chat(String request);

    String chatExpertSpring(String request);

    AnswerResponse getResponse(QuestionRequest questionRequest);

    AnswerResponse translate(QuestionRequest questionRequest, String to);

}
