package com.marjo.rag.document_service.infrastructure.adapter.in.web;

public record DocumentResponse(String id, String fileName, int chunksCount) {
}