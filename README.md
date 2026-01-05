# System Performance Analysis: RPC vs REST vs GraphQL

**Author:** Soufiane Aboualam
**Project:** Comparative Study of Microservice Communication Protocols

This repository contains a comprehensive benchmark suite designed to evaluate the performance characteristics of various API architectures in a High-Performance Hotel Reservation context.

## 🚀 Technology Stack

- **Core Backend:** Java 17, Spring Boot 3
- **Protocols:**
  - **gRPC:** HTTP/2 + Protobuf
  - **GraphQL:** Apollo Server (Node.js)
  - **SOAP:** JAX-WS (Legacy standard comparison)
  - **REST:** JSON over HTTP/1.1
- **Monitoring & Observability:**
  - Prometheus (Metrics)
  - Grafana (Visualization)
  - Jaeger (Distributed Tracing)
- **Infrastructure:** Docker Compose

## 🛠️ Deployment Instructions

### Infrastructure Layer
Start the observability stack (Postgres, Prometheus, Grafana, Jaeger):
```bash
docker-compose up -d
```

### Service Layer

**1. Java Spring Boot Server (Multi-Protocol)**
Hosting REST, gRPC, and SOAP endpoints.
```bash
cd backend/spring-server
./mvnw spring-boot:run
```
_Ensure standard Maven compilation is complete to generate Protobuf/JAXB sources._

**2. Node.js GraphQL Gateway**
```bash
cd backend/graphql-server
npm install && npm start
```

## 📊 Performance Benchmarking

We utilize `k6` for high-concurrency load testing.

**Execute Benchmark Suite:**
```markdown
k6 run benchmarks/k6-script.js
```

### Access Points
- **Grafana Dashboard:** `http://localhost:3000` (Default credentials: admin/admin)
- **Jaeger Tracing:** `http://localhost:16686`
- **Application Metrics:** `http://localhost:9090` (Prometheus)

---
*Developed by Soufiane Aboualam for Advanced Scalability Analysis.*