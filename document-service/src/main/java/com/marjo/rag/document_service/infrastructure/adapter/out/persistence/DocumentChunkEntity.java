package com.marjo.rag.document_service.infrastructure.adapter.out.persistence;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "document_chunks")
public class DocumentChunkEntity {

    @Id
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "document_id")
    private DocumentEntity document;

    @Column(columnDefinition = "TEXT")
    private String text;

    private int chunkIndex;

    public DocumentChunkEntity() {}

    public DocumentChunkEntity(UUID id, DocumentEntity document, String text, int chunkIndex) {
        this.id = id;
        this.document = document;
        this.text = text;
        this.chunkIndex = chunkIndex;
    }

    public UUID getId() { return id; }
    public DocumentEntity getDocument() { return document; }
    public String getText() { return text; }
    public int getChunkIndex() { return chunkIndex; }
}