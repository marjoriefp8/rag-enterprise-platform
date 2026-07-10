package com.marjo.rag.document_service.application.usecase;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.marjo.rag.document_service.domain.model.Document;
import com.marjo.rag.document_service.domain.model.DocumentChunk;
import com.marjo.rag.document_service.domain.port.in.UploadDocumentUseCase;
import com.marjo.rag.document_service.domain.port.out.DocumentIndexPort;
import com.marjo.rag.document_service.domain.port.out.DocumentRepositoryPort;
import com.marjo.rag.document_service.domain.port.out.EmbeddingPort;

public class UploadDocumentService implements UploadDocumentUseCase {
    private final DocumentRepositoryPort documentRepositoryPort;
    private final EmbeddingPort embeddingPort;
    private final DocumentIndexPort documentIndexPort;

    public UploadDocumentService(DocumentRepositoryPort documentRepositoryPort,
                                  EmbeddingPort embeddingPort,
                                  DocumentIndexPort documentIndexPort) {
        this.documentRepositoryPort = documentRepositoryPort;
        this.embeddingPort = embeddingPort;
        this.documentIndexPort = documentIndexPort;
    }

    @Override
    public Document uploadDocument(String fileName, String content) {
        List<String> textChunks = splitIntoChunks(content, 500);
        List<float[]> embeddings = embeddingPort.generateEmbeddings(textChunks);

        List<DocumentChunk> chunks = new ArrayList<>();
        UUID documentId = UUID.randomUUID();

        for (int i = 0; i < textChunks.size(); i++) {
            chunks.add(new DocumentChunk(
                    UUID.randomUUID(),
                    documentId,
                    textChunks.get(i),
                    embeddings.get(i),
                    i
            ));
        }

        Document document = new Document(documentId, fileName, content, chunks, Instant.now());
        Document saved = documentRepositoryPort.save(document);

        documentIndexPort.indexChunks(documentId, fileName, chunks);

        return saved;
    }

    private List<String> splitIntoChunks(String text, int chunkSize) {
        List<String> chunks = new ArrayList<>();
        for (int i = 0; i < text.length(); i += chunkSize) {
            chunks.add(text.substring(i, Math.min(text.length(), i + chunkSize)));
        }
        return chunks;
    }
}