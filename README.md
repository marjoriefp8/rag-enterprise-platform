# RAG Enterprise Platform

Sistema RAG (Retrieval Augmented Generation) distribuido, construido con microservicios Java usando arquitectura hexagonal, Spring AI y modelos LLM locales vía Ollama.

## Arquitectura

El sistema está compuesto por 3 microservicios independientes que se comunican mediante service discovery (Eureka):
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

**discovery-server** — Servidor Eureka para registro y descubrimiento de servicios.

**document-service** — Recibe documentos, los divide en chunks, genera embeddings con Ollama y los indexa en PostgreSQL usando pgvector. Arquitectura hexagonal completa (domain / application / infrastructure).

**chat-service** — Recibe preguntas, busca contexto relevante en pgvector mediante búsqueda semántica, y genera respuestas usando el LLM local a través de Spring AI ChatClient. Arquitectura hexagonal completa.

## Tecnologías

- **Java 21**
- **Spring Boot 4.1**
- **Spring AI 2.0** (integración con Ollama y pgvector)
- **Spring Cloud / Netflix Eureka** (service discovery)
- **PostgreSQL + pgvector** (base de datos vectorial)
- **Ollama** (modelos LLM locales: `llama3.1` para chat, `nomic-embed-text` para embeddings)
- **Docker & Docker Compose**
- **Arquitectura hexagonal** (ports & adapters) en cada microservicio

## Arquitectura hexagonal

Cada microservicio sigue el patrón ports & adapters:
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

Esto permite que el dominio sea independiente de Spring, JPA u Ollama — se pueden cambiar las implementaciones de infraestructura sin tocar la lógica de negocio.

## Cómo ejecutar

### Requisitos previos
- Docker Desktop
- Ollama instalado localmente con los modelos:
ollama pull nomic-embed-text
ollama pull llama3.1

### Levantar todo el sistema

```bash
docker compose up --build
```

Esto levanta PostgreSQL+pgvector, discovery-server, document-service y chat-service, todos conectados entre sí.

### Subir un documento

```bash
curl -X POST http://localhost:8081/api/documents \
  -H "Content-Type: application/json" \
  -d '{"fileName": "empresa.txt", "content": "Tu contenido aquí..."}'
```

### Hacer una pregunta (RAG)

```bash
curl -X POST http://localhost:8082/api/chat \
  -H "Content-Type: application/json" \
  -d '{"question": "Tu pregunta aquí"}'
```

### Ver servicios registrados

Eureka Dashboard: http://localhost:8761

## Puertos

| Servicio | Puerto |
|----------|--------|
| discovery-server (Eureka) | 8761 |
| document-service | 8081 |
| chat-service | 8082 |
| PostgreSQL | 5432 |