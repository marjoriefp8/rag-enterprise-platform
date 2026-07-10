package com.marjo.rag.document_service.domain.port.out;

import com.marjo.rag.document_service.domain.model.Document;

public interface DocumentRepositoryPort {
    Document save(Document document);
}