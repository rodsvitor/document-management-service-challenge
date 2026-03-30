# 📄 Document Management Service

## 🚀 Quick Start

To run the project locally, simply execute:

```bash
docker compose -f docker/docker-compose.yml up -d
```

This will start:

- PostgreSQL
- MinIO
- Document Management Service (API)

---

## 📚 API Documentation (Swagger)

Once the application is running, you can access the API documentation here:

👉 http://localhost:8080/swagger-ui/index.html#

---

## ⬇️ Downloading Documents

Documents are **not served directly by the API as files**.

Instead, the system uses **secure temporary download URLs**.

### Flow:

1. Client requests download endpoint
2. API generates a **pre-signed URL from MinIO**
3. Client downloads the file directly from MinIO

### Benefits:

- No load on API servers
- Faster downloads
- Secure time-limited access
- Scales efficiently for large files

---

## 🚀 Overview

This project implements a backend API for managing large PDF documents, designed to handle files of up to **500MB** while operating under a strict **50MB memory constraint**.

The system allows users to:

- Upload PDF documents with metadata
- Search documents with flexible filters
- Download documents securely via temporary URLs

The solution emphasizes **scalability, memory efficiency, and clean architecture principles**.

---

## 🏗️ Architecture

This project follows **Hexagonal Architecture (Ports & Adapters)** to ensure separation of concerns and high testability.

### Layers

- **Domain**: Core business models and interfaces
- **Application**: Use cases and orchestration logic
- **Adapters (In/Out)**:
  - Inbound: REST Controllers
  - Outbound: Database (JPA), MinIO
- **Infrastructure**: Configuration (MinIO, etc.)

### Benefits

- Decoupled business logic
- Easy to test (mockable ports)
- Clear boundaries between layers

---

## 📦 Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- MinIO (S3-compatible storage)
- Docker & Docker Compose
- JUnit 5 / Mockito

---

## 📤 Upload Flow (Key Feature)

The upload process is designed to handle large files efficiently:

1. Client sends multipart request
2. File is processed as a **stream (InputStream)**
3. Stream is sent directly to MinIO
4. Metadata is stored in PostgreSQL

### ⚠️ Memory Strategy

To comply with the **50MB memory limit**, the system:

- Does NOT load files into memory
- Uses `InputStream` from `MultipartFile`
- Streams data directly to MinIO

```java
file.getInputStream()
```

```java
.stream(inputStream, size, -1)
```

### Result

- Constant memory usage
- Supports files up to 500MB
- Safe for concurrent uploads

---

## 🔍 Search

Supports flexible filtering:

- User
- Document name (partial match)
- Tags

### Features

- Pagination (`page`, `size`)
- Sorting by `created_at DESC`
- Dynamic queries using JPA Specifications

### Tag Filtering

Current implementation uses **OR semantics**:

> Documents matching ANY of the provided tags are returned

This can be extended to **AND semantics** using `GROUP BY + HAVING`.

---

## 🗄️ Database Design

### Tables

- `document`
- `document_tag`

### Design Decisions

- Tags are normalized (1:N relationship)
- Indexes added for performance:
  - user
  - document name
  - created_at
  - tag

---

## 🪣 Storage (MinIO)

Files are stored using the structure:

```
document-bucket/
  ├─ user1/
  │  ├─ doc1.pdf
  │  ├─ doc2.pdf
```

### Features

- Bucket auto-creation on startup
- Pre-signed URLs for secure access

---

## ⚙️ Configuration

All configuration is externalized via environment variables:

- Database credentials
- MinIO credentials
- Service settings

---

## 🐳 Running the Project

If needed again:

```bash
docker compose -f docker/docker-compose.yml up -d
```

---

## 🧪 Testing

### Unit Tests

- Use cases tested with mocked dependencies

### Integration Tests

- Can be extended using Testcontainers for:
  - PostgreSQL
  - MinIO

---

## 📊 Logging

Key operations are logged:

- Upload start
- Upload completion

Example:

```
Starting upload: user=rodrigo, file=doc.pdf
Finished upload: id=..., path=...
```

---

## ⚠️ Assumptions & Trade-offs

- Only PDF files are supported
- Tag filtering uses OR semantics
- Basic error handling implemented (can be extended)
- Testcontainers not fully implemented due to time constraints

---

## 🏆 Highlights

- Handles **500MB uploads under 50MB memory limit**
- Uses **streaming for efficiency**
- Clean **Hexagonal Architecture**
- Scalable storage with MinIO
- Production-ready patterns

---

## 📌 Possible Improvements

- AND-based tag filtering
- Full Testcontainers integration
- Authentication & authorization
- File deduplication
- Retry mechanisms for storage

---

## 💬 Final Notes

This solution prioritizes **correctness, scalability, and maintainability**, focusing especially on the most critical requirement of the challenge: **efficient handling of large file uploads and downloads under strict memory constraints**.