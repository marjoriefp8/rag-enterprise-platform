package com.marjo.rag.document_service.domain.port.in;

import com.marjo.rag.document_service.domain.model.Document;

public interface UploadDocumentUseCase {
    Document uploadDocument(String fileName, String content);
}