package com.marjo.rag.document_service.infrastructure.config;

import com.marjo.rag.document_service.application.usecase.UploadDocumentService;
import com.marjo.rag.document_service.domain.port.out.DocumentIndexPort;
import com.marjo.rag.document_service.domain.port.out.DocumentRepositoryPort;
import com.marjo.rag.document_service.domain.port.out.EmbeddingPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public UploadDocumentService uploadDocumentService(
            DocumentRepositoryPort documentRepositoryPort,
            EmbeddingPort embeddingPort,
            DocumentIndexPort documentIndexPort) {
        return new UploadDocumentService(documentRepositoryPort, embeddingPort, documentIndexPort);
    }
}