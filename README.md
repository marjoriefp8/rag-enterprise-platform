# RAG Enterprise Platform

Distributed RAG (Retrieval Augmented Generation) system built with Java microservices using hexagonal architecture, Spring AI, and local LLMs via Ollama.

## Architecture

The system is composed of 3 independent microservices that communicate via service discovery (Eureka):
┌─────────────────┐     ┌──────────────────┐
│ discovery-server │◄────┤  document-service │
│    (Eureka)      │     │   (ingesta docs)   │
└─────────────────┘     └──────────────────┘
▲                        │
│                        ▼
┌──────────────────┐     ┌─────────────────┐
│   chat-service    │     │   PostgreSQL     │
│  (RAG / preguntas) │────►│   + pgvector     │
└──────────────────┘     └─────────────────┘
│
▼
┌─────────────────┐
│     Ollama       │
│  (LLM local)      │
└─────────────────┘


**discovery-server** — Eureka server for service registration and discovery.

**document-service** — Receives documents, splits them into chunks, generates embeddings with Ollama, and indexes them in PostgreSQL using pgvector. Full hexagonal architecture (domain / application / infrastructure).

**chat-service** — Receives questions, retrieves relevant context from pgvector via semantic search, and generates answers using the local LLM through Spring AI's ChatClient. Full hexagonal architecture.

## Tech Stack

- **Java 21**
- **Spring Boot 4.1**
- **Spring AI 2.0** (Ollama and pgvector integration)
- **Spring Cloud / Netflix Eureka** (service discovery)
- **PostgreSQL + pgvector** (vector database)
- **Ollama** (local LLMs: `llama3.1` for chat, `nomic-embed-text` for embeddings)
- **Docker & Docker Compose**
- **Hexagonal architecture** (ports & adapters) in each microservice

## Hexagonal Architecture

Each microservice follows the ports & adapters pattern:

src/main/java/.../
├── domain/              → Lógica de negocio pura, sin dependencias de frameworks
│   ├── model/
│   └── port/
│       ├── in/          → Casos de uso (qué puede hacer el sistema)
│       └── out/         → Contratos hacia infraestructura (qué necesita el dominio)
├── application/
│   └── usecase/         → Implementación de los casos de uso
└── infrastructure/
├── adapter/
│   ├── in/web/       → Controllers REST
│   └── out/          → Adaptadores JPA, Ollama, VectorStore
└── config/           → Configuración de beans (inyección de dependencias)

This keeps the domain independent of Spring, JPA, or Ollama — infrastructure implementations can be swapped without touching the business logic.

## How to Run

### Prerequisites
- Docker Desktop
- Ollama installed locally with the following models:

ollama pull nomic-embed-text
ollama pull llama3.1


### Start the full system

```bash
docker compose up --build
```

This spins up PostgreSQL+pgvector, discovery-server, document-service, and chat-service, all connected to each other.

### Upload a document

```bash
curl -X POST http://localhost:8081/api/documents \
  -H "Content-Type: application/json" \
  -d '{"fileName": "company.txt", "content": "Your content here..."}'
```

### Ask a question (RAG)

```bash
curl -X POST http://localhost:8082/api/chat \
  -H "Content-Type: application/json" \
  -d '{"question": "Your question here"}'
```

### View registered services

Eureka Dashboard: http://localhost:8761

## Ports

| Service | Port |
|----------|--------|
| discovery-server (Eureka) | 8761 |
| document-service | 8081 |
| chat-service | 8082 |
| PostgreSQL | 5432 |
