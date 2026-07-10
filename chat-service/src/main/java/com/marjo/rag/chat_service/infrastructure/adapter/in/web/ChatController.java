package com.marjo.rag.chat_service.infrastructure.adapter.in.web;

import com.marjo.rag.chat_service.domain.model.ChatMessage;
import com.marjo.rag.chat_service.domain.port.in.AskQuestionUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final AskQuestionUseCase askQuestionUseCase;

    public ChatController(AskQuestionUseCase askQuestionUseCase) {
        this.askQuestionUseCase = askQuestionUseCase;
    }

    @PostMapping
    public ResponseEntity<ChatResponse> ask(@RequestBody ChatRequest request) {
        ChatMessage message = askQuestionUseCase.ask(request.question());
        return ResponseEntity.ok(new ChatResponse(message.getAnswer()));
    }
}