## 🏗️ Microservices Architecture - Java Implementation

A comprehensive exploration of distributed systems patterns implemented with Spring Cloud and modern tooling. This project demonstrates production-ready microservices architecture.

### **🔧 Core Patterns Implemented**
*   **Service Discovery:** Eureka Server for dynamic service registration and discovery
*   **API Gateway:** Spring Cloud Gateway as single entry point with routing and filtering
*   **Configuration Management:** Centralized config server with version-controlled properties
*   **Service Communication:**
    *   **Synchronous:** OpenFeign and RestTemplate for REST-based communication
    *   **Asynchronous:** Apache Kafka for event-driven, decoupled messaging
*   **Observability:** Distributed tracing with Zipkin and metrics with Spring Boot Actuator
*   **Security:** OAuth2/OpenID Connect integration with Keycloak identity provider

### **🐳 Infrastructure**
*   **Containerization:** All services containerized with Docker
*   **Orchestration:** Multi-service environment managed with Docker Compose
