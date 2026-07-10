package com.marjo.rag.chat_service.domain.port.out;

import java.util.List;

public interface DocumentSearchPort {
    List<String> searchRelevantContext(String question, int topK);
}