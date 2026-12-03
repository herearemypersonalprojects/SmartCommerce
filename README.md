
# SmartCommerce

## Overview

SmartCommerce is a distributed e-commerce search and management
platform based on Microservices Architecture, Hexagonal Architecture
(Ports and Adapters), Domain-Driven Design (DDD), and
Event-Driven Architecture (EDA).

The project aims to implement a scalable, resilient, maintainable,
and cloud-native e-commerce platform using modern software
engineering practices and technologies.

SmartCommerce covers the complete software development lifecycle,
from domain modeling and backend development to frontend development,
automated testing, containerization, continuous integration,
continuous deployment, and production monitoring.

## Table of Contents

- [Objectives](#objectives)
- [Functional Features](#functional-features)
- [Technology Stack](#technology-stack)
- [System Architecture](#system-architecture)
- [Hexagonal Architecture](#hexagonal-architecture)
- [Microservices](#microservices)
- [Event-Driven Architecture](#event-driven-architecture)
- [Data Architecture](#data-architecture)
- [Architecture and Design Patterns](#architecture-and-design-patterns)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Build](#build)
- [Run Locally](#run-locally)
- [API Endpoints](#api-endpoints)
- [Testing Strategy](#testing-strategy)
- [CI/CD](#cicd)
- [Security](#security)
- [Observability](#observability)
- [Development Roadmap](#development-roadmap)
- [Development Status](#development-status)

## Objectives

- Build independent, maintainable, and scalable microservices.
- Apply Hexagonal Architecture and Domain-Driven Design.
- Keep business logic independent from technical infrastructure.
- Develop RESTful Web Services using Java and Spring Boot.
- Implement synchronous and asynchronous communication.
- Implement event-driven communication using Apache Kafka.
- Provide near real-time product indexing and full-text search.
- Implement polyglot persistence using PostgreSQL, Cassandra,
  and Elasticsearch.
- Implement distributed caching using Redis.
- Develop a responsive frontend using React and Redux.
- Implement reliable distributed data processing.
- Automate application building, testing, and deployment.
- Deploy and orchestrate microservices using Kubernetes.
- Implement security, observability, and resilience mechanisms.
- Apply modern software engineering best practices.

## Functional Features

### Product Catalog

- Create, update, retrieve, and delete products.
- Manage product categories.
- Manage product descriptions and prices.
- Manage product availability.
- Import and update large product catalogs.
- Support pagination, sorting, and filtering.

### Search Engine

- Full-text product search.
- Near real-time product indexing.
- Incremental indexing.
- Full catalog reindexing.
- Search result pagination.
- Faceted search.
- Product filtering and sorting.
- Search autocomplete.
- Fuzzy search.
- Synonym management.
- Search relevance optimization.

### Shopping Cart

- Add products to the shopping cart.
- Remove products from the shopping cart.
- Update product quantities.
- Calculate the total order amount.
- Manage frontend application state using Redux Toolkit.

### Order Management

- Create customer orders.
- Retrieve order information.
- Manage order status.
- Validate product availability.
- Publish order-related events.
- Handle distributed business workflows.

### Activity Management

- Track product-related events.
- Track customer activities.
- Store and retrieve activity history.
- Process events asynchronously.
- Support high-volume distributed writes.

## Technology Stack

### Backend

| Technology | Purpose |
|---|---|
| Java 25 LTS | Backend development |
| Spring Boot 4 | Microservices framework |
| Spring Framework | Dependency injection and application infrastructure |
| Spring MVC | RESTful Web Services |
| Spring Data JPA | Relational database access |
| Spring Data Redis | Redis integration and distributed caching |
| Hibernate | Object-relational mapping |
| Spring Data Cassandra | Cassandra integration |
| Spring Data Elasticsearch | Elasticsearch integration |
| Spring Kafka | Event-driven communication |
| Spring Security | Authentication and authorization |
| Spring Boot Actuator | Health checks and application monitoring |
| Bean Validation | Input data validation |
| Jackson | JSON serialization and deserialization |
| Maven | Dependency management and build automation |
| Maven Wrapper | Reproducible Maven builds |

### Frontend

| Technology | Purpose |
|---|---|
| ReactJS | User interface development |
| JavaScript ES6+ | Frontend application logic |
| Redux Toolkit | Application state management |
| React Redux | React and Redux integration |
| React Router | Client-side routing |
| HTML5 | Web page structure |
| CSS | User interface styling |
| Vite | Frontend development and build tool |
| npm | Frontend dependency management |

### Data and Messaging

| Technology | Purpose |
|---|---|
| PostgreSQL | Product and order persistence |
| Apache Cassandra | Distributed activity and event history storage |
| Elasticsearch | Product indexing and full-text search |
| Redis | Distributed caching and high-speed data access |
| Apache Kafka | Event streaming and distributed messaging |
| Kafka KRaft | Kafka metadata and cluster management |
| Flyway | Database schema versioning and migration |

### Cloud and Infrastructure

| Technology | Purpose |
|---|---|
| Docker | Application containerization |
| Docker Compose | Local multi-container environment |
| Kubernetes | Container orchestration |
| kind | Local Kubernetes cluster |
| Nginx | Reverse proxy and frontend hosting |
| Microservices | Independent application components |

### Version Control and CI/CD

| Technology | Purpose |
|---|---|
| Git | Source code version control |
| GitHub | Source code hosting |
| GitLab CI/CD | Continuous integration and deployment |
| GitLab Runner | CI/CD pipeline execution |
| Container Registry | Container image storage |

### Testing and Code Quality

| Technology | Purpose |
|---|---|
| JUnit | Unit testing |
| Mockito | Mocking and isolated testing |
| Testcontainers | Integration testing |
| Spring Boot Test | Application integration testing |
| MockMvc | REST API testing |
| ArchUnit | Architecture rule verification |
| JaCoCo | Code coverage analysis |

### Observability and Performance

| Technology | Purpose |
|---|---|
| Micrometer | Application metrics |
| Prometheus | Metrics collection |
| Grafana | Monitoring dashboards |
| OpenTelemetry | Distributed observability |
| SLF4J | Logging abstraction |
| Logback | Application logging |
| Gatling | Load and performance testing |

## System Architecture

SmartCommerce follows a distributed microservices architecture
combined with Hexagonal Architecture, Domain-Driven Design,
and Event-Driven Architecture.

The system supports both synchronous and asynchronous
communication between independent microservices.

### Architectural Principles

- Domain-centric design.
- Separation of business logic from infrastructure.
- Dependency Inversion Principle.
- Loose coupling and high cohesion.
- Independent microservice deployment.
- Database per Service.
- Polyglot Persistence.
- Distributed caching using Redis.
- Synchronous communication through REST APIs.
- Asynchronous communication through Apache Kafka.
- Eventual Consistency where appropriate.
- Horizontal scalability.
- Fault tolerance and resilience.
- Testability and maintainability.
- Security and observability by design.

### High-Level Architecture

```mermaid
flowchart TD

    USER[User]

    FRONTEND[ReactJS / Redux Toolkit]

    GATEWAY[API Gateway / Reverse Proxy]

    CATALOG[Catalog Service]
    SEARCH[Search Service]
    ORDER[Order Service]
    ACTIVITY[Activity Service]

    KAFKA[Apache Kafka]

    CATALOG_DB[(PostgreSQL - Catalog)]
    ORDER_DB[(PostgreSQL - Orders)]
    ELASTICSEARCH[(Elasticsearch)]
    CASSANDRA[(Apache Cassandra)]

    USER --> FRONTEND
    FRONTEND --> GATEWAY

    GATEWAY --> CATALOG
    GATEWAY --> SEARCH
    GATEWAY --> ORDER
    GATEWAY --> ACTIVITY

    CATALOG --> CATALOG_DB
    ORDER --> ORDER_DB
    SEARCH --> ELASTICSEARCH
    ACTIVITY --> CASSANDRA

    ORDER -->|REST API| CATALOG

    CATALOG -->|Product Events| KAFKA
    ORDER -->|Order Events| KAFKA

    KAFKA -->|Product Events| SEARCH
    KAFKA -->|Activity Events| ACTIVITY
    KAFKA -->|Product and Order Events| ACTIVITY
```

## Hexagonal Architecture

Each microservice follows Hexagonal Architecture, also known
as Ports and Adapters Architecture.

The main objective is to isolate business logic from technical
infrastructure and external systems.

The architecture is organized around three main areas:

### Domain

The domain represents the core business logic of the application.

Responsibilities:

- Business entities.
- Value objects.
- Business rules and invariants.
- Domain services.
- Domain events.
- Business exceptions.

The domain layer must remain independent from external
frameworks and infrastructure technologies.

It must not depend on Spring Boot, Hibernate, PostgreSQL,
Cassandra, Elasticsearch, Redis, Kafka, or HTTP APIs.

### Application

The application layer coordinates business use cases.

Responsibilities:

- Use case definitions.
- Use case implementations.
- Input ports.
- Output ports.
- Application services.
- Business workflow orchestration.
- Coordination of business operations.

The application layer depends on the domain layer and defines
the contracts required to interact with external systems.

### Infrastructure

The infrastructure layer provides technical implementations
of the ports defined by the application.

Responsibilities:

- REST controllers.
- Kafka consumers.
- Kafka producers.
- Database repositories.
- Redis cache implementations.
- JPA entities.
- Elasticsearch documents.
- Cassandra persistence models.
- Technical DTOs and mappers.
- External API clients.
- Spring Boot configuration.
- Dependency injection.
- Security and monitoring configuration.

### Ports and Adapters

```mermaid
flowchart TD

    REST[REST Controller]
    CONSUMER[Kafka Consumer]

    subgraph CORE[Application Core]

        INPUT[Input Ports / Use Cases]
        SERVICE[Application Services]
        DOMAIN[Domain Model and Business Rules]
        OUTPUT[Output Ports]

        INPUT --> SERVICE
        SERVICE --> DOMAIN
        SERVICE --> OUTPUT

    end

    REST --> INPUT
    CONSUMER --> INPUT

    POSTGRES[PostgreSQL Adapter]
    ELASTIC[Elasticsearch Adapter]
    CASSANDRA[Cassandra Adapter]
    PRODUCER[Kafka Producer Adapter]

    POSTGRES -. Implements .-> OUTPUT
    ELASTIC -. Implements .-> OUTPUT
    CASSANDRA -. Implements .-> OUTPUT
    PRODUCER -. Implements .-> OUTPUT
```

### Dependency Rules

- The domain layer does not depend on the application
  or infrastructure layers.
- The application layer depends on the domain layer.
- Infrastructure adapters depend on application ports
  and domain models where necessary.
- Business logic must not depend directly on technical
  implementations.
- External systems interact with the application through
  well-defined ports and adapters.
- Dependencies are directed toward the application core.

### Dependency Inversion

```mermaid
flowchart LR

    SERVICE[Application Service]
    PORT[Repository Port]
    ADAPTER[PostgreSQL Adapter]
    DATABASE[(PostgreSQL)]

    SERVICE --> PORT
    ADAPTER -. Implements .-> PORT
    ADAPTER --> DATABASE
```

The application service depends on a repository interface
rather than a concrete database implementation.

This makes it possible to replace an in-memory repository
with a PostgreSQL adapter without modifying the core
business logic.

### Domain and Persistence Model Separation

Domain entities and persistence entities are separated.

For example:

- `Product`: Pure Java domain entity.
- `ProductJpaEntity`: PostgreSQL persistence entity.
- `ProductPersistenceMapper`: Conversion between the
  domain model and persistence model.

This separation prevents technical persistence concerns
from polluting the business domain.

## Microservices

| Service | Port | Responsibility | Storage |
|---|---:|---|---|
| API Gateway | 8080 | API routing and centralized entry point | N/A |
| Catalog Service | 8081 | Product catalog management | PostgreSQL |
| Search Service | 8082 | Product indexing and search | Elasticsearch |
| Order Service | 8083 | Order management | PostgreSQL |
| Activity Service | 8084 | Activity and event history | Cassandra |
| Frontend | 5173 | E-commerce user interface | Redux Store |

### Catalog Service

Responsible for managing product catalog data.

Main responsibilities:

- Product lifecycle management.
- Product validation.
- Product category management.
- Price management.
- Product persistence.
- Product event publication.
- Catalog import and update operations.

### Search Service

Responsible for product indexing and search.

Main responsibilities:

- Consume product-related Kafka events.
- Index and update Elasticsearch documents.
- Delete obsolete documents.
- Execute full-text search queries.
- Manage filters and aggregations.
- Provide autocomplete functionality.
- Optimize search relevance.
- Support full and incremental indexing.

### Order Service

Responsible for customer order management.

Main responsibilities:

- Create customer orders.
- Validate product information.
- Calculate order amounts.
- Manage order lifecycle.
- Persist order information.
- Publish order-related events.
- Coordinate distributed business workflows.

### Activity Service

Responsible for storing and retrieving application activities.

Main responsibilities:

- Consume business events from Kafka.
- Store activity history in Cassandra.
- Track product-related activities.
- Track customer-related activities.
- Provide activity history APIs.
- Support high-volume event processing.

### API Gateway

Responsible for providing a unified entry point to the system.

Main responsibilities:

- Route incoming requests.
- Centralize API access.
- Support authentication and authorization.
- Apply cross-cutting policies.
- Support rate limiting and request tracing.

## Event-Driven Architecture

SmartCommerce uses Apache Kafka to enable asynchronous
communication between microservices.

Microservices publish business events instead of directly
coupling their internal processing to other services.

### Kafka Topics

| Topic | Producer | Consumer |
|---|---|---|
| product.events | Catalog Service | Search Service, Activity Service |
| order.events | Order Service | Activity Service |
| activity.events | Activity event producers | Activity Service |

### Business Events

Examples of supported business events:

- PRODUCT_CREATED
- PRODUCT_UPDATED
- PRODUCT_DELETED
- PRODUCT_VIEWED
- ORDER_CREATED
- ORDER_UPDATED
- ORDER_CONFIRMED
- ORDER_CANCELLED

### Product Creation and Indexing Workflow

```mermaid
sequenceDiagram

    actor User
    participant Catalog as Catalog Service
    participant PostgreSQL
    participant Kafka
    participant Search as Search Service
    participant Elasticsearch
    participant Activity as Activity Service
    participant Cassandra

    User->>Catalog: Create product

    Catalog->>PostgreSQL: Save product and outbox event
    PostgreSQL-->>Catalog: Transaction committed

    Catalog-->>User: HTTP 201 Created

    Catalog->>Kafka: Publish PRODUCT_CREATED

    par Product indexing
        Kafka->>Search: PRODUCT_CREATED
        Search->>Elasticsearch: Index product
    and Activity history
        Kafka->>Activity: PRODUCT_CREATED
        Activity->>Cassandra: Store activity
    end
```

### Event Processing Principles

- Asynchronous communication.
- Durable event storage.
- Partition-based ordering.
- Independent consumer groups.
- At-least-once delivery handling.
- Idempotent event processing.
- Event versioning.
- Retry mechanisms.
- Dead Letter Topics.
- Consumer lag monitoring.
- Transactional Outbox Pattern.

## Data Architecture

SmartCommerce follows the Polyglot Persistence principle.

Each data storage technology is selected according to its
specific business requirements and access patterns.

### PostgreSQL

PostgreSQL is the source of truth for transactional
business data.

Use cases:

- Product catalog.
- Product categories.
- Customer orders.
- Transactional business operations.
- Transactional outbox events.

Key characteristics:

- ACID transactions.
- Relational data modeling.
- Data integrity.
- SQL queries.
- Indexing and query optimization.
- Transaction isolation.

### Elasticsearch

Elasticsearch provides optimized search capabilities.

Use cases:

- Full-text product search.
- Product indexing.
- Search relevance.
- Faceted search.
- Aggregations.
- Autocomplete.
- Fuzzy search.

Elasticsearch stores a search-oriented projection of the
product catalog.

PostgreSQL remains the authoritative source of product data.

### Apache Cassandra

Cassandra provides distributed storage for high-volume
activity and event history.

Use cases:

- Product activity history.
- Customer activity history.
- Business event history.
- Time-based queries.
- High-throughput writes.

Key characteristics:

- Distributed architecture.
- Horizontal scalability.
- Partition-based data modeling.
- Tunable consistency.
- Query-driven data modeling.
- High write throughput.

### Database per Service

Each microservice owns its data and exposes its business
capabilities through APIs or events.

Microservices must not directly access databases owned
by other services.

| Microservice | Data ownership |
|---|---|
| Catalog Service | Product catalog database |
| Search Service | Product search indices |
| Order Service | Order database |
| Activity Service | Activity history keyspace |

## Architecture and Design Patterns

The project progressively implements the following
architectural principles and design patterns:

### Architectural Patterns

- Microservices Architecture.
- Hexagonal Architecture (Ports and Adapters).
- Domain-Driven Design (DDD).
- Event-Driven Architecture (EDA).
- Polyglot Persistence.
- Database per Service.
- API Gateway Pattern.
- CQRS (Command Query Responsibility Segregation).

### Object-Oriented Design Principles

- SOLID Principles.
- Dependency Inversion Principle (DIP).
- Dependency Injection (DI).
- Separation of Concerns (SoC).
- Don't Repeat Yourself (DRY).
- Keep It Simple (KISS).
- High Cohesion and Loose Coupling.

### Application Design Patterns

- Repository Pattern.
- Adapter Pattern.
- Strategy Pattern.
- Factory Pattern.
- Mapper Pattern.
- Data Transfer Object (DTO).
- Builder Pattern.
- Value Object Pattern.

### Distributed System Patterns

- Transactional Outbox Pattern.
- Saga Pattern.
- Eventual Consistency.
- Idempotent Consumer.
- Retry Pattern.
- Circuit Breaker.
- Dead Letter Topic.
- Timeout Pattern.
- Optimistic Locking.
- Event Versioning.

These patterns will be introduced progressively when
they address concrete business or technical requirements.

## Project Structure

### Maven Multi-Module Architecture

SmartCommerce uses a Maven multi-module structure.

Each microservice is independently executable and deployable.

The parent Maven project centralizes dependency versions,
plugin configuration, and common build settings.

The following structure represents the target architecture:

```text
smartcommerce/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .mvn/
├── .gitignore
├── .gitlab-ci.yml
├── README.md
│
├── common-events/
│   ├── pom.xml
│   └── src/
│
├── catalog-service/
│   ├── pom.xml
│   └── src/
│
├── search-service/
│   ├── pom.xml
│   └── src/
│
├── order-service/
│   ├── pom.xml
│   └── src/
│
├── activity-service/
│   ├── pom.xml
│   └── src/
│
├── api-gateway/
│   ├── pom.xml
│   └── src/
│
├── frontend/
│   ├── package.json
│   └── src/
│
├── infrastructure/
│   ├── postgres/
│   ├── cassandra/
│   ├── elasticsearch/
│   ├── kafka/
│   └── monitoring/
│
├── docker/
│   ├── Dockerfiles
│   └── docker-compose.yml
│
├── k8s/
│   ├── base/
│   └── overlays/
│
├── scripts/
│
└── docs/
    ├── architecture/
    ├── api/
    └── adr/
```

### Microservice Internal Structure

Each microservice follows a similar hexagonal structure.

Example: Catalog Service.

```text
catalog-service/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/fr/smartcommerce/catalog/
    │   │   │
    │   │   ├── CatalogServiceApplication.java
    │   │   │
    │   │   ├── domain/
    │   │   │   ├── model/
    │   │   │   ├── service/
    │   │   │   ├── event/
    │   │   │   ├── exception/
    │   │   │   └── valueobject/
    │   │   │
    │   │   ├── application/
    │   │   │   ├── port/
    │   │   │   │   ├── in/
    │   │   │   │   └── out/
    │   │   │   ├── service/
    │   │   │   └── command/
    │   │   │
    │   │   └── infrastructure/
    │   │       ├── adapter/
    │   │       │   ├── in/
    │   │       │   │   ├── rest/
    │   │       │   │   │   ├── dto/
    │   │       │   │   │   └── mapper/
    │   │       │   │   └── messaging/
    │   │       │   │
    │   │       │   └── out/
    │   │       │       ├── persistence/
    │   │       │       │   ├── entity/
    │   │       │       │   ├── repository/
    │   │       │       │   └── mapper/
    │   │       │       ├── messaging/
    │   │       │       │   └── kafka/
    │   │       │       └── client/
    │   │       │
    │   │       ├── config/
    │   │       └── security/
    │   │
    │   └── resources/
    │       ├── application.yml
    │       └── db/
    │           └── migration/
    │
    └── test/
        └── java/fr/smartcommerce/catalog/
            ├── domain/
            ├── application/
            ├── infrastructure/
            └── architecture/
```

## Prerequisites

### Current Requirements

- Java Development Kit (JDK) 25.
- Git.
- Maven Wrapper.

### Additional Requirements

The following tools will be introduced in later phases:

- Node.js.
- npm.
- Docker.
- Docker Compose.
- Kubernetes.
- kubectl.
- kind.
- GitLab Runner.

### Development Environment

Recommended development environment:

- macOS, Linux, or Windows.
- IntelliJ IDEA.
- Visual Studio Code for frontend development.
- Postman or curl for REST API testing.

### Infrastructure Ports

| Component | Port |
|---|---:|
| API Gateway | 8080 |
| Catalog Service | 8081 |
| Search Service | 8082 |
| Order Service | 8083 |
| Activity Service | 8084 |
| React Frontend | 5173 |
| PostgreSQL | 5432 |
| Apache Kafka | 9092 |
| Elasticsearch | 9200 |
| Cassandra | 9042 |
| Prometheus | 9090 |
| Grafana | 3000 |

## Build

Verify the Java version:

```bash
java -version
```

Verify the Maven Wrapper:

```bash
./mvnw -version
```

Build the entire Maven multi-module project:

```bash
./mvnw clean verify
```

Build Catalog Service and its required modules:

```bash
./mvnw -pl catalog-service -am clean package
```

Run unit tests:

```bash
./mvnw test
```

Analyze project dependencies:

```bash
./mvnw dependency:tree
```

## Run Locally

Start Catalog Service:

```bash
./mvnw -pl catalog-service spring-boot:run
```

Alternatively, run the executable JAR:

```bash
java -jar \
  catalog-service/target/catalog-service-0.0.1-SNAPSHOT.jar
```

Check Catalog Service status:

```bash
curl http://localhost:8081/api/v1/catalog/status
```

Expected response:

```json
{
  "service": "catalog-service",
  "status": "running"
}
```

Check application health:

```bash
curl http://localhost:8081/actuator/health
```

Expected response:

```json
{
  "status": "UP"
}
```

## API Endpoints

### API Conventions

- RESTful API design.
- JSON request and response format.
- API versioning using `/api/v1`.
- Appropriate HTTP status codes.
- Standardized error responses.
- Request validation.
- Pagination, sorting, and filtering.
- Idempotency for applicable operations.

### Currently Implemented Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/v1/catalog/status | Catalog Service status |
| GET | /actuator/health | Application health check |

### Planned Catalog Service Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/v1/products | Create a product |
| GET | /api/v1/products | Retrieve products |
| GET | /api/v1/products/{id} | Retrieve a product |
| PUT | /api/v1/products/{id} | Update a product |
| DELETE | /api/v1/products/{id} | Delete a product |

### Planned Search Service Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/v1/search | Search products |
| GET | /api/v1/search/suggestions | Retrieve suggestions |
| GET | /api/v1/search/facets | Retrieve search facets |

### Planned Order Service Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/v1/orders | Create an order |
| GET | /api/v1/orders | Retrieve orders |
| GET | /api/v1/orders/{id} | Retrieve an order |
| POST | /api/v1/orders/{id}/cancel | Cancel an order |

### Planned Activity Service Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/v1/activities | Retrieve authorized activities |
| GET | /api/v1/activities/products/{id} | Retrieve product activities |
| GET | /api/v1/activities/orders/{id} | Retrieve order activities |

## Testing Strategy

SmartCommerce follows a multi-level testing strategy.

### Unit Testing

- Test domain entities and business rules.
- Test value objects.
- Test application use cases.
- Test application services.
- Mock external dependencies through output ports.
- Execute business logic tests without starting Spring Boot.

### Integration Testing

- Test PostgreSQL integration.
- Test Kafka producers and consumers.
- Test Elasticsearch integration.
- Test Cassandra integration.
- Use Testcontainers for isolated infrastructure.
- Test database migrations.

### REST API Testing

- Test HTTP requests and responses.
- Test input validation.
- Test error handling.
- Test HTTP status codes.
- Test JSON serialization and deserialization.

### Architecture Testing

Use ArchUnit to enforce architectural boundaries.

Examples:

- Domain classes must not depend on infrastructure.
- Domain classes must not depend on Spring or JPA.
- Application classes must not depend on infrastructure.
- REST controllers must access business use cases
  through application contracts.

### End-to-End Testing

- Validate complete business workflows.
- Test product creation and asynchronous indexing.
- Test product search.
- Test order creation.
- Test event processing across multiple microservices.

### Performance Testing

- Search response time.
- Indexing throughput.
- Kafka consumer lag.
- API throughput.
- Database performance.
- Concurrent request handling.

## CI/CD

GitHub is used as the primary source code repository.

GitLab CI/CD will be integrated during a later development
phase to automate building, testing, packaging, and deployment.

The integration mechanism between GitHub and GitLab
will be selected during the CI/CD implementation phase.

### Target CI/CD Pipeline

```mermaid
flowchart TD

    GIT[Git Push]
    VALIDATE[Validate]
    BUILD[Build]
    UNIT[Unit Tests]
    INTEGRATION[Integration Tests]
    QUALITY[Code Quality]
    DOCKER[Build Docker Images]
    REGISTRY[Container Registry]
    DEPLOY[Deploy to Kubernetes]
    VERIFY[Deployment Verification]

    GIT --> VALIDATE
    VALIDATE --> BUILD
    BUILD --> UNIT
    UNIT --> INTEGRATION
    INTEGRATION --> QUALITY
    QUALITY --> DOCKER
    DOCKER --> REGISTRY
    REGISTRY --> DEPLOY
    DEPLOY --> VERIFY
```

### Version Control Strategy

The project follows Conventional Commits.

| Prefix | Purpose |
|---|---|
| feat | New feature |
| fix | Bug fix |
| refactor | Code refactoring |
| test | Test implementation |
| docs | Documentation |
| build | Build configuration |
| ci | CI/CD configuration |
| perf | Performance improvement |
| chore | Technical maintenance |

Example:

```bash
git commit -m "feat: implement product creation use case"
```

## Security

Security will be introduced progressively.

Target security capabilities:

- Spring Security.
- OAuth 2.0 and OpenID Connect.
- JWT-based authentication.
- Role-based access control.
- API authorization.
- Input validation.
- Secure secret management.
- HTTPS communication.
- CORS configuration.
- Dependency vulnerability scanning.
- Container image security.
- Rate limiting.
- Protection against common OWASP vulnerabilities.

## Observability

SmartCommerce will progressively implement observability
across its distributed components.

### Logging

- Structured application logs.
- Centralized logging.
- Correlation IDs.
- Business event logging.
- Error tracking.

### Metrics

- HTTP request throughput.
- HTTP response time.
- Error rate.
- JVM memory and CPU usage.
- Database connection pool metrics.
- Kafka producer and consumer metrics.
- Kafka consumer lag.
- Elasticsearch indexing performance.

### Distributed Tracing

- End-to-end request tracing.
- Inter-service communication tracing.
- Kafka event correlation.
- Trace context propagation.
- Distributed performance analysis.

### Health Checks

- Spring Boot Actuator health endpoints.
- Kubernetes Liveness Probes.
- Kubernetes Readiness Probes.
- Kubernetes Startup Probes.

## Development Roadmap

The project is implemented incrementally.

Each phase introduces new technologies and architectural
concepts through practical implementation.

### Phase 1 - Project Initialization

- [ ] Create GitHub repository
- [ ] Configure Java 25
- [ ] Configure Maven multi-module project
- [ ] Configure Maven Wrapper
- [ ] Create Catalog Service
- [ ] Implement initial REST endpoint
- [ ] Configure Spring Boot Actuator
- [ ] Create project documentation

### Phase 2 - Catalog Service and Hexagonal Architecture

- [ ] Implement domain model
- [ ] Implement value objects
- [ ] Define business rules
- [ ] Define input ports
- [ ] Define output ports
- [ ] Implement application use cases
- [ ] Implement in-memory persistence adapter
- [ ] Implement REST controllers
- [ ] Implement DTOs and mappers
- [ ] Implement request validation
- [ ] Implement global exception handling
- [ ] Implement unit tests
- [ ] Verify architecture rules

### Phase 3 - PostgreSQL and Persistence

- [ ] Configure PostgreSQL using Docker
- [ ] Configure Spring Data JPA
- [ ] Implement JPA persistence entities
- [ ] Implement PostgreSQL persistence adapter
- [ ] Implement domain and persistence mappings
- [ ] Configure Hibernate
- [ ] Implement Flyway migrations
- [ ] Implement transaction management
- [ ] Implement pagination and sorting
- [ ] Implement integration tests

### Phase 4 - Apache Kafka

- [ ] Configure Kafka in KRaft mode
- [ ] Understand topics and partitions
- [ ] Define business event contracts
- [ ] Implement Kafka producer adapter
- [ ] Implement Kafka consumer adapter
- [ ] Configure consumer groups
- [ ] Implement event serialization
- [ ] Implement event processing
- [ ] Configure retries and Dead Letter Topics

### Phase 5 - Search Service and Elasticsearch

- [ ] Configure Elasticsearch
- [ ] Create Search Service
- [ ] Implement hexagonal architecture
- [ ] Define Elasticsearch mappings
- [ ] Implement Kafka event consumption
- [ ] Implement product indexing
- [ ] Implement incremental indexing
- [ ] Implement full catalog reindexing
- [ ] Implement full-text search
- [ ] Implement filters and aggregations
- [ ] Implement autocomplete
- [ ] Optimize search relevance

### Phase 6 - Order Service

- [ ] Create Order Service
- [ ] Implement order domain model
- [ ] Implement order use cases
- [ ] Configure independent PostgreSQL database
- [ ] Implement order REST APIs
- [ ] Implement inter-service REST communication
- [ ] Implement order event publication
- [ ] Implement order lifecycle management

### Phase 7 - Activity Service and Cassandra

- [ ] Configure Cassandra
- [ ] Create Activity Service
- [ ] Design query-driven data models
- [ ] Define partition keys
- [ ] Define clustering keys
- [ ] Implement Cassandra persistence adapter
- [ ] Implement Kafka event consumption
- [ ] Implement activity history APIs

### Phase 8 - ReactJS and Redux

- [ ] Initialize React application using Vite
- [ ] Learn JavaScript ES6+ fundamentals
- [ ] Implement React components
- [ ] Implement React hooks
- [ ] Configure React Router
- [ ] Implement REST API integration
- [ ] Implement product catalog interface
- [ ] Implement search interface
- [ ] Configure Redux Toolkit
- [ ] Implement shopping cart
- [ ] Implement order interface
- [ ] Implement responsive CSS design

### Phase 9 - Automated Testing

- [ ] Extend unit test coverage
- [ ] Configure Mockito
- [ ] Implement REST API tests
- [ ] Implement Testcontainers integration tests
- [ ] Implement architecture tests
- [ ] Implement end-to-end tests
- [ ] Configure JaCoCo
- [ ] Define quality gates

### Phase 10 - Docker

- [ ] Create backend Dockerfiles
- [ ] Create frontend Dockerfile
- [ ] Configure Docker Compose
- [ ] Configure container networking
- [ ] Configure persistent volumes
- [ ] Configure environment variables
- [ ] Optimize container images
- [ ] Run the complete application locally

### Phase 11 - Kubernetes

- [ ] Create local Kubernetes cluster
- [ ] Configure namespaces
- [ ] Create Deployments
- [ ] Create Kubernetes Services
- [ ] Configure ConfigMaps
- [ ] Configure Secrets
- [ ] Configure StatefulSets
- [ ] Configure persistent storage
- [ ] Configure health probes
- [ ] Configure API Gateway
- [ ] Implement horizontal scaling
- [ ] Test rolling updates and recovery

### Phase 12 - CI/CD

- [ ] Configure GitLab integration with GitHub
- [ ] Configure GitLab Runner
- [ ] Implement build pipeline
- [ ] Automate unit tests
- [ ] Automate integration tests
- [ ] Automate Docker image builds
- [ ] Configure Container Registry
- [ ] Automate Kubernetes deployment
- [ ] Implement deployment verification

### Phase 13 - Advanced Distributed Architecture

- [ ] Implement Transactional Outbox Pattern
- [ ] Implement reliable event publication
- [ ] Implement Idempotent Consumer
- [ ] Implement business event versioning
- [ ] Implement CQRS
- [ ] Implement Saga Pattern
- [ ] Implement Circuit Breaker
- [ ] Implement distributed workflow recovery
- [ ] Implement fault tolerance mechanisms

### Phase 14 - Security and Production Readiness

- [ ] Implement Spring Security
- [ ] Configure OAuth 2.0 and JWT
- [ ] Implement role-based access control
- [ ] Configure application metrics
- [ ] Configure Prometheus
- [ ] Configure Grafana
- [ ] Implement distributed tracing
- [ ] Implement centralized logging
- [ ] Implement performance tests
- [ ] Optimize database queries
- [ ] Optimize Elasticsearch indexing
- [ ] Optimize Kafka throughput
- [ ] Perform security reviews
- [ ] Document production deployment

## Development Guidelines

- Write clean, readable, and maintainable code.
- Use meaningful class, method, and variable names.
- Use English for source code and technical documentation.
- Keep business logic independent from infrastructure.
- Prefer composition over inheritance where appropriate.
- Avoid unnecessary abstractions and premature optimization.
- Write automated tests for business functionality.
- Keep each microservice independently deployable.
- Document important architectural decisions.
- Use small, focused Git commits.
- Never commit credentials, secrets, or sensitive information.

## Architecture Decision Records

Important architectural decisions will be documented
using Architecture Decision Records (ADRs).

Planned ADRs:

- ADR-001: Maven Multi-Module Architecture.
- ADR-002: Hexagonal Architecture.
- ADR-003: Domain-Driven Design.
- ADR-004: Microservices Architecture.
- ADR-005: Event-Driven Communication with Kafka.
- ADR-006: Polyglot Persistence.
- ADR-007: Database per Service.
- ADR-008: Transactional Outbox Pattern.
- ADR-009: Kubernetes Deployment Strategy.

Architecture Decision Records will be stored in:

```text
docs/adr/
```

## Development Status

**Current phase: Phase 1 - Project Initialization**

SmartCommerce is under active development.

The architecture, technology stack, project structure,
functional features, and roadmap described in this document
represent the target system.

Components and functionalities are implemented incrementally.

Only completed and validated features should be considered
operational.

This README is maintained as living documentation and will
evolve throughout the development lifecycle.
