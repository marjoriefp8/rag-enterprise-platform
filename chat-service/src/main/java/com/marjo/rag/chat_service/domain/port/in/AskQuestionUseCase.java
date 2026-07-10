package com.marjo.rag.chat_service.domain.port.in;

import com.marjo.rag.chat_service.domain.model.ChatMessage;

public interface AskQuestionUseCase {
    ChatMessage ask(String question);
}