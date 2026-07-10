package com.marjo.rag.document_service.infrastructure.adapter.out.persistence;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "documents")

public class DocumentEntity {
    @Id
    private UUID id;

    private String fileName;

    @Column(columnDefinition = "TEXT")
    private String content;

    private Instant createdAt;

    @OneToMany(mappedBy = "document", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DocumentChunkEntity> chunks;

    public DocumentEntity() {}

    public DocumentEntity(UUID id, String fileName, String content, Instant createdAt, List<DocumentChunkEntity> chunks) {
        this.id = id;
        this.fileName = fileName;
        this.content = content;
        this.createdAt = createdAt;
        this.chunks = chunks;
    }

    public UUID getId() { return id; }
    public String getFileName() { return fileName; }
    public String getContent() { return content; }
    public Instant getCreatedAt() { return createdAt; }
    public List<DocumentChunkEntity> getChunks() { return chunks; }
    public void setChunks(List<DocumentChunkEntity> chunks) { this.chunks = chunks; }
}

