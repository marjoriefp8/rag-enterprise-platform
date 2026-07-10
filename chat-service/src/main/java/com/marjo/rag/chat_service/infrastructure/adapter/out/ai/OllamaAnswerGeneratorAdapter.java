package com.marjo.rag.chat_service.infrastructure.adapter.out.ai;

import com.marjo.rag.chat_service.domain.port.out.AnswerGeneratorPort;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OllamaAnswerGeneratorAdapter implements AnswerGeneratorPort {

    private final ChatClient chatClient;

    public OllamaAnswerGeneratorAdapter(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @Override
    public String generateAnswer(String question, List<String> context) {
        String contextText = String.join("\n---\n", context);

        String systemPrompt = """
                Eres un asistente que responde preguntas basándote ÚNICAMENTE
                en el siguiente contexto. Si la respuesta no está en el contexto,
                di 'No tengo esa información en los documentos disponibles.'
                
                CONTEXTO:
                %s
                """.formatted(contextText);

        return chatClient.prompt()
                .system(systemPrompt)
                .user(question)
                .call()
                .content();
    }
}