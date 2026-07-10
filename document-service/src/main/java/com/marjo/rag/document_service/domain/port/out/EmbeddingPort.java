package com.marjo.rag.document_service.domain.port.out;

import java.util.List;

public interface EmbeddingPort {
    List<float[]> generateEmbeddings(List<String> texts);
}