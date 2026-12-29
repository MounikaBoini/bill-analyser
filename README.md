# Bill Analyser

A local-first, offline-AI, serverless-ready web application that extracts structured financial data from uploaded bills and invoices (`.jpg`, `.png`, `.pdf`) and turns them into an interactive analytics dashboard.

> **Current Status:** Phase 1 (Walking Skeleton) — PostgreSQL 17 Docker setup, Spring Boot backend scaffold, and health check endpoint.

## Planned Architecture & Tech Stack
- **Backend:** Java 21, Spring Boot, Spring Data JPA, Spring AI (Ollama offline VLM), Resilience4j, Bucket4j
- **Database:** PostgreSQL 17 (Dockerized with persistent named volume)
- **Frontend (Upcoming):** React 19, Vite, TypeScript, Tailwind CSS, Recharts
- **Containerization:** Docker & Docker Compose

## Project Structure
```text
.
├── docker-compose.yaml          # Local PostgreSQL 17 container
├── .env.example                 # Environment variable template (no real secrets)
├── backend-java/                # Spring Boot application (com.mounikaboini.billanalyser)
│   ├── pom.xml
│   └── src/main/java/com/mounikaboini/billanalyser/
│       ├── BillAnalyserApplication.java
│       └── health/              # Health check controller, DTO, and status enum
└── docs/adr/                    # Architecture Decision Records (ADRs)