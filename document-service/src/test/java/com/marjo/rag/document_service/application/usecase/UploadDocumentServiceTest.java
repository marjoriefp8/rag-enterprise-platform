package com.marjo.rag.document_service.application.usecase;

import com.marjo.rag.document_service.domain.model.Document;
import com.marjo.rag.document_service.domain.model.DocumentChunk;
import com.marjo.rag.document_service.domain.port.out.DocumentIndexPort;
import com.marjo.rag.document_service.domain.port.out.DocumentRepositoryPort;
import com.marjo.rag.document_service.domain.port.out.EmbeddingPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

class UploadDocumentServiceTest {

    private DocumentRepositoryPort documentRepositoryPort;
    private EmbeddingPort embeddingPort;
    private DocumentIndexPort documentIndexPort;
    private UploadDocumentService uploadDocumentService;

    @BeforeEach
    void setUp() {
        documentRepositoryPort = mock(DocumentRepositoryPort.class);
        embeddingPort = mock(EmbeddingPort.class);
        documentIndexPort = mock(DocumentIndexPort.class);
        uploadDocumentService = new UploadDocumentService(documentRepositoryPort, embeddingPort, documentIndexPort);
    }

    @Test
    void deberiaDividirTextoEnChunksYGenerarEmbeddings() {
        String fileName = "test.txt";
        String content = "Este es un contenido de prueba para verificar el chunking";

        when(embeddingPort.generateEmbeddings(anyList()))
                .thenReturn(List.of(new float[]{0.1f, 0.2f, 0.3f}));

        when(documentRepositoryPort.save(any(Document.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Document result = uploadDocumentService.uploadDocument(fileName, content);

        assertThat(result).isNotNull();
        assertThat(result.getFileName()).isEqualTo(fileName);
        assertThat(result.getContent()).isEqualTo(content);
        assertThat(result.getChunks()).isNotEmpty();

        verify(embeddingPort, times(1)).generateEmbeddings(anyList());
        verify(documentRepositoryPort, times(1)).save(any(Document.class));
        verify(documentIndexPort, times(1)).indexChunks(any(), eq(fileName), anyList());
    }

    @Test
    void deberiaDividirTextoLargoEnMultiplesChunks() {
        String content = "a".repeat(1200);

        when(embeddingPort.generateEmbeddings(anyList()))
                .thenAnswer(invocation -> {
                    List<String> chunks = invocation.getArgument(0);
                    return chunks.stream()
                            .map(c -> new float[]{0.1f})
                            .toList();
                });

        when(documentRepositoryPort.save(any(Document.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Document result = uploadDocumentService.uploadDocument("largo.txt", content);

        assertThat(result.getChunks()).hasSize(3);
    }
}