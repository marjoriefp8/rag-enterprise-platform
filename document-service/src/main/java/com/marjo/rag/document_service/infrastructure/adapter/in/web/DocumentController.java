package com.marjo.rag.document_service.infrastructure.adapter.in.web;
import com.marjo.rag.document_service.domain.model.Document;
import com.marjo.rag.document_service.domain.port.in.UploadDocumentUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {
    private final UploadDocumentUseCase uploadDocumentUseCase;

    public DocumentController(UploadDocumentUseCase uploadDocumentUseCase) {
        this.uploadDocumentUseCase = uploadDocumentUseCase;
    }

    @PostMapping
    public ResponseEntity<DocumentResponse> upload(@RequestBody DocumentRequest request) {
        Document document = uploadDocumentUseCase.uploadDocument(request.fileName(), request.content());
        return ResponseEntity.ok(new DocumentResponse(
                document.getId().toString(),
                document.getFileName(),
                document.getChunks().size()
        ));
    }
    
}
