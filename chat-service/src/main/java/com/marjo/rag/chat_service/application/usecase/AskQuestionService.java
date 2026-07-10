package com.marjo.rag.chat_service.application.usecase;

import com.marjo.rag.chat_service.domain.model.ChatMessage;
import com.marjo.rag.chat_service.domain.port.in.AskQuestionUseCase;
import com.marjo.rag.chat_service.domain.port.out.AnswerGeneratorPort;
import com.marjo.rag.chat_service.domain.port.out.DocumentSearchPort;

import java.util.List;

public class AskQuestionService implements AskQuestionUseCase {

    private final DocumentSearchPort documentSearchPort;
    private final AnswerGeneratorPort answerGeneratorPort;

    public AskQuestionService(DocumentSearchPort documentSearchPort, AnswerGeneratorPort answerGeneratorPort) {
        this.documentSearchPort = documentSearchPort;
        this.answerGeneratorPort = answerGeneratorPort;
    }

    @Override
    public ChatMessage ask(String question) {
        List<String> context = documentSearchPort.searchRelevantContext(question, 3);
        String answer = answerGeneratorPort.generateAnswer(question, context);
        return new ChatMessage(question, answer);
    }
}