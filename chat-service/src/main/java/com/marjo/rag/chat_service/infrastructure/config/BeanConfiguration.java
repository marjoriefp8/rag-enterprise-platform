package com.marjo.rag.chat_service.infrastructure.config;

import com.marjo.rag.chat_service.application.usecase.AskQuestionService;
import com.marjo.rag.chat_service.domain.port.out.AnswerGeneratorPort;
import com.marjo.rag.chat_service.domain.port.out.DocumentSearchPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public AskQuestionService askQuestionService(
            DocumentSearchPort documentSearchPort,
            AnswerGeneratorPort answerGeneratorPort) {
        return new AskQuestionService(documentSearchPort, answerGeneratorPort);
    }
}