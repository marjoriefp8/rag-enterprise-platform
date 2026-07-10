package com.marjo.rag.document_service.infrastructure.adapter.out.persistence;

import org.springframework.stereotype.Component;

import com.marjo.rag.document_service.domain.model.DocumentChunk;
import com.marjo.rag.document_service.domain.model.Document;
import com.marjo.rag.document_service.domain.port.out.DocumentRepositoryPort;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class DocumentPersistenceAdapter implements DocumentRepositoryPort {
    private final DocumentJpaRepository jpaRepository;

    public DocumentPersistenceAdapter(DocumentJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Document save(Document document) {
        DocumentEntity entity = toEntity(document);
        DocumentEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    private DocumentEntity toEntity(Document document) {
        DocumentEntity entity = new DocumentEntity(
                document.getId(),
                document.getFileName(),
                document.getContent(),
                document.getCreatedAt(),
                null
        );

        List<DocumentChunkEntity> chunkEntities = document.getChunks().stream()
                .map(chunk -> new DocumentChunkEntity(
                        chunk.getId(),
                        entity,
                        chunk.getText(),
                        chunk.getChunkIndex()
                ))
                .collect(Collectors.toList());

        entity.setChunks(chunkEntities);
        return entity;
    }

    private Document toDomain(DocumentEntity entity) {
        List<DocumentChunk> chunks = entity.getChunks().stream()
                .map(c -> new DocumentChunk(c.getId(), entity.getId(), c.getText(), null, c.getChunkIndex()))
                .collect(Collectors.toList());

        return new Document(entity.getId(), entity.getFileName(), entity.getContent(), chunks, entity.getCreatedAt());
    }
}