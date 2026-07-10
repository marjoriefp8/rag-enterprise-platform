package com.marjo.rag.chat_service.infrastructure.adapter.out.ai;

import com.marjo.rag.chat_service.domain.port.out.DocumentSearchPort;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class VectorStoreSearchAdapter implements DocumentSearchPort {

    private final VectorStore vectorStore;

    public VectorStoreSearchAdapter(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Override
    public List<String> searchRelevantContext(String question, int topK) {
        SearchRequest request = SearchRequest.builder()
                .query(question)
                .topK(topK)
                .build();

        List<Document> results = vectorStore.similaritySearch(request);

        return results.stream()
                .map(Document::getText)
                .collect(Collectors.toList());
    }
}