package com.marjo.rag.document_service.domain.model;

import java.util.UUID;

public class DocumentChunk {
    private UUID id;
    private UUID documentId;
    private String text;
    private float[] embedding;
    private int chunkIndex;

    public DocumentChunk(UUID id, UUID documentId, String text, float[] embedding, int chunkIndex) {
        this.id = id;
        this.documentId = documentId;
        this.text = text;
        this.embedding = embedding;
        this.chunkIndex = chunkIndex;
    }

    public UUID getId() { return id; }
    public UUID getDocumentId() { return documentId; }
    public String getText() { return text; }
    public float[] getEmbedding() { return embedding; }
    public int getChunkIndex() { return chunkIndex; }
    
}
