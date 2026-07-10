package com.marjo.rag.document_service.infrastructure.adapter.out.ai;

import com.marjo.rag.document_service.domain.model.DocumentChunk;
import com.marjo.rag.document_service.domain.port.out.DocumentIndexPort;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class VectorStoreIndexAdapter implements DocumentIndexPort {

    private final VectorStore vectorStore;

    public VectorStoreIndexAdapter(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Override
    public void indexChunks(UUID documentId, String fileName, List<DocumentChunk> chunks) {
        List<Document> aiDocuments = chunks.stream()
                .map(chunk -> new Document(
                        chunk.getId().toString(),
                        chunk.getText(),
                        Map.of(
                                "documentId", documentId.toString(),
                                "fileName", fileName,
                                "chunkIndex", chunk.getChunkIndex()
                        )
                ))
                .collect(Collectors.toList());

        vectorStore.add(aiDocuments);
    }
}