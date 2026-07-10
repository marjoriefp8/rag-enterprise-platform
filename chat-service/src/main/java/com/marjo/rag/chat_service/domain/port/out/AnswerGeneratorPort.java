package com.marjo.rag.chat_service.domain.port.out;

import java.util.List;

public interface AnswerGeneratorPort {
    String generateAnswer(String question, List<String> context);
}