package com.marjo.rag.document_service.domain.model;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
public class Document {
    
    private UUID id;
    private String fileName;
    private String content;
    private List<DocumentChunk> chunks;
    private Instant createdAt;

    public Document(UUID id, String fileName, String content, List<DocumentChunk> chunks, Instant createdAt) {
        this.id = id;
        this.fileName = fileName;
        this.content = content;
        this.chunks = chunks;
        this.createdAt = createdAt;
    }

    public UUID getId() { return id; }
    public String getFileName() { return fileName; }
    public String getContent() { return content; }
    public List<DocumentChunk> getChunks() { return chunks; }
    public Instant getCreatedAt() { return createdAt; }
}
