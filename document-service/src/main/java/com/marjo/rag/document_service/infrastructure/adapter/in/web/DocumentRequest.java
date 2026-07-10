package com.marjo.rag.document_service.infrastructure.adapter.in.web;

public record DocumentRequest(String fileName, String content) {
}