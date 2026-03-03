# Sync-Scribe: High-Performance Collaborative Editor Backend

Sync-Scribe is a distributed backend system designed for real-time collaborative document editing. It uses Operational Transformation (OT) for conflict resolution and a multi-tier storage strategy (PostgreSQL + Redis + MinIO).

## Prerequisites

- **Java 21** or higher
- **Maven 3.8+**
- **Docker & Docker Compose**

## Getting Started

### 1. Clone the Repository
```bash
git clone https://github.com/your-username/collab-doc-mvn.git
cd collab-doc-mvn
```

### 2. Start Infrastructure Services
Use Docker Compose to launch PostgreSQL, Redis, and MinIO:
```bash
docker-compose up -d
```

### 3. Build the Project
Install dependencies and build the JAR file:
```bash
mvn clean install
```

### 4. Run the Application
Start the Spring Boot application:
```bash
mvn spring-boot:run
```
The server will start on `http://localhost:8080`.

## Architecture Highlights
- **Real-time**: WebSockets (STOMP) + Redis Pub/Sub.
- **Conflict Resolution**: Custom OT Engine for Insert/Delete operations.
- **Storage**: 
  - **Hot**: Redis for immediate delta buffering.
  - **Cold**: PostgreSQL for metadata and document snapshots.
  - **Assets**: MinIO for S3-compatible object storage.
- **Security**: JWT-based authentication with Spring Security.

## Testing the API
Refer to [API-DOC.txt](API-DOC.txt) for detailed curl examples and STOMP message formats.
