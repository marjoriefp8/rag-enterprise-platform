package com.marjo.rag.chat_service.application.usecase;

import com.marjo.rag.chat_service.domain.model.ChatMessage;
import com.marjo.rag.chat_service.domain.port.out.AnswerGeneratorPort;
import com.marjo.rag.chat_service.domain.port.out.DocumentSearchPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class AskQuestionServiceTest {

    private DocumentSearchPort documentSearchPort;
    private AnswerGeneratorPort answerGeneratorPort;
    private AskQuestionService askQuestionService;

    @BeforeEach
    void setUp() {
        documentSearchPort = mock(DocumentSearchPort.class);
        answerGeneratorPort = mock(AnswerGeneratorPort.class);
        askQuestionService = new AskQuestionService(documentSearchPort, answerGeneratorPort);
    }

    @Test
    void deberiaBuscarContextoYGenerarRespuesta() {
        String question = "Quien es el CEO de TechCorp";
        List<String> context = List.of("TechCorp fue fundada en 2010. El CEO es Roberto Mendez.");

        when(documentSearchPort.searchRelevantContext(eq(question), anyInt()))
                .thenReturn(context);

        when(answerGeneratorPort.generateAnswer(eq(question), eq(context)))
                .thenReturn("Roberto Mendez es el CEO de TechCorp.");

        ChatMessage result = askQuestionService.ask(question);

        assertThat(result.getQuestion()).isEqualTo(question);
        assertThat(result.getAnswer()).isEqualTo("Roberto Mendez es el CEO de TechCorp.");

        verify(documentSearchPort, times(1)).searchRelevantContext(eq(question), anyInt());
        verify(answerGeneratorPort, times(1)).generateAnswer(eq(question), eq(context));
    }

    @Test
    void deberiaBuscarLosTop3ResultadosMasRelevantes() {
        String question = "Cual es el horario de soporte";

        when(documentSearchPort.searchRelevantContext(anyString(), anyInt()))
                .thenReturn(List.of("contexto1", "contexto2"));

        when(answerGeneratorPort.generateAnswer(anyString(), anyList()))
                .thenReturn("respuesta de prueba");

        askQuestionService.ask(question);

        verify(documentSearchPort).searchRelevantContext(question, 3);
    }
}