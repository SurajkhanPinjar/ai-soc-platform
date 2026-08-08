# 🛡️ AI SOC Platform

> AI-powered Security Operations Center (SOC) & Intelligent Log Analysis Platform built using Java, Spring Boot, Apache Kafka, OpenSearch, PostgreSQL (pgvector), LangChain4j, Ollama and Retrieval-Augmented Generation (RAG).

---

# 🚀 Project Overview



Modern production systems generate millions of logs every day.

Engineers spend significant time manually:

- Searching logs
- Finding root causes
- Understanding incidents
- Reading documentation
- Correlating services
- Preparing incident reports

The goal of AI SOC Platform is to automate these activities using modern Backend Engineering and Generative AI.

The platform ingests application logs in real time, enriches them, indexes them into OpenSearch, retrieves relevant business documentation using RAG, and leverages Large Language Models (LLMs) to generate intelligent incident summaries and root cause suggestions.

---

# 🎯 Project Goals

Build a production-style platform demonstrating:

- Event-Driven Architecture
- Distributed Systems
- Real-time Log Processing
- Search Infrastructure
- Retrieval-Augmented Generation (RAG)
- AI-assisted Incident Analysis
- Enterprise-grade Backend Development

---

# 🏗 High-Level Architecture

```
                Applications
                     │
                     ▼
             Ingestion Service
                     │
                     ▼
             Apache Kafka (Logs)
                     │
                     ▼
            Processor Service
        ┌────────────┴────────────┐
        ▼                         ▼
 OpenSearch                 PostgreSQL + pgvector
        │                         │
        │                    Business Documents
        │                         │
        └────────────┬────────────┘
                     ▼
                 AI Service
                     │
             LangChain4j + Ollama
                     │
                     ▼
          Root Cause Analysis
          Incident Summary
          AI Recommendations
                     │
                     ▼
            Dashboard Service
```

---

# 🏢 Real-world Inspiration

This project is inspired by platforms like:

- Splunk
- Datadog
- Elastic Stack
- New Relic
- Dynatrace
- Microsoft Sentinel
- CrowdStrike Falcon
- Grafana Loki

The objective is **not** to recreate these platforms, but to build a focused MVP that demonstrates the same core engineering principles.

---

# 📦 Project Modules

## common

Shared library used by all services.

Responsibilities:

- Shared DTOs
- Kafka Events
- Constants
- Exceptions
- Utility Classes
- Common Models

---

## ingestion-service

Receives application logs and publishes them to Kafka.

Responsibilities:

- REST APIs
- Log Validation
- Kafka Producer
- Event Publishing

---

## processor-service

Consumes logs from Kafka and prepares them for indexing.

Responsibilities:

- Kafka Consumer
- Log Parsing
- Log Enrichment
- Metadata Extraction
- OpenSearch Indexing

---

## ai-service

The intelligence layer of the platform.

Responsibilities:

- Retrieval-Augmented Generation (RAG)
- LangChain4j
- Ollama Integration
- Embeddings
- Vector Search
- Prompt Engineering
- Incident Analysis
- Root Cause Analysis
- AI Recommendations

---

## dashboard-service

Provides REST APIs for searching logs and viewing incidents.

Responsibilities:

- Search APIs
- Incident History
- Dashboard APIs
- OpenSearch Queries

---

# 🧠 AI Features

Current Version

- AI Incident Summary
- Root Cause Suggestions
- RAG over Business Documents
- Local LLM (Ollama)
- Prompt Engineering

Future Versions

- AI Agents
- Multi-Agent Workflows
- Hugging Face Models
- Re-ranking
- LoRA Fine-tuning
- MCP Integration
- Autonomous Incident Resolution

---

# ⚙️ Technology Stack

## Backend

- Java 21
- Spring Boot 3.5
- Spring Validation
- Maven
- REST APIs

---

## Messaging

- Apache Kafka

---

## Search

- OpenSearch

---

## Database

- PostgreSQL
- pgvector

---

## AI

- LangChain4j
- Ollama
- Embeddings
- Vector Database
- RAG
- Prompt Engineering

---

## DevOps

- Docker
- Docker Compose

---

# 📚 Core Computer Science Concepts Demonstrated

- Data Structures
- Algorithms
- Object-Oriented Design
- SOLID Principles
- Design Patterns
- Event-Driven Architecture
- Distributed Systems
- Clean Architecture
- Microservices
- System Design
- Concurrency
- Scalability
- Asynchronous Processing

---

# 🧱 Architectural Principles

- Clean Architecture
- Layered Architecture
- Ports & Adapters
- Dependency Injection
- Interface-based Design
- Single Responsibility Principle
- Event-driven Communication

---

# 🔄 Data Flow

Application

↓

Ingestion Service

↓

Kafka

↓

Processor Service

↓

OpenSearch

↓

Dashboard

↓

User searches logs

↓

Relevant Logs + Business Documents

↓

AI Service (RAG)

↓

LLM

↓

AI Response

---

# 📄 Business Knowledge Integration

The platform supports uploading enterprise documentation such as:

- Confluence Documents
- PDF Runbooks
- SOP Documents
- Incident Playbooks
- API Documentation
- Architecture Documents

These documents are converted into embeddings and stored in pgvector.

When an incident occurs:

Logs

+

Business Knowledge

↓

Retriever

↓

Prompt Builder

↓

LLM

↓

Context-aware AI Response

---

# 📈 Future Roadmap

## Version 1

- Kafka
- OpenSearch
- Dashboard
- AI Incident Summary

---

## Version 2

- RAG
- Business Documents
- Embeddings

---

## Version 3

- AI Agents
- Workflow Orchestration

---

## Version 4

- Hugging Face Integration
- Re-ranking Models
- Evaluation Framework

---

## Version 5

- LoRA Fine-tuning
- Domain-specific Incident Model

---

# 🎯 Learning Outcomes

This project demonstrates hands-on experience with:

✅ Java Backend Development

✅ Spring Boot

✅ Apache Kafka

✅ OpenSearch

✅ PostgreSQL

✅ Vector Databases

✅ LangChain4j

✅ Retrieval-Augmented Generation

✅ Prompt Engineering

✅ Distributed Systems

✅ AI System Design

✅ Event-driven Architecture

✅ Enterprise Software Development

---

# 👨‍💻 Target Audience

This project is designed for engineers preparing for:

- Oracle GenAI Engineer
- Visa Agentic AI Engineer
- Postman AI Engineer
- Yahoo AI Productivity Engineer
- Apple Search & GenAI
- Atlassian
- Razorpay
- PhonePe
- Rippling
- Walmart Global Tech
- Adobe
- Microsoft
- AI-first Product Companies

---

# 📜 License

This project is built for learning, research, and portfolio purposes.