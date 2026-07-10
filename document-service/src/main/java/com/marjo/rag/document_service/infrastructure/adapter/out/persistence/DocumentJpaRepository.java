package com.marjo.rag.document_service.infrastructure.adapter.out.persistence;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
public interface DocumentJpaRepository extends JpaRepository<DocumentEntity, UUID> {
}