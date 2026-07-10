package com.marjo.rag.document_service.domain.port.out;

import com.marjo.rag.document_service.domain.model.DocumentChunk;

import java.util.List;
import java.util.UUID;

public interface DocumentIndexPort {
    void indexChunks(UUID documentId, String fileName, List<DocumentChunk> chunks);
}