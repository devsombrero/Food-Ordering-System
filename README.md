# Food Ordering System

## Overview

The Food Ordering System is a robust, scalable, and distributed application built on a microservices architecture. It is designed to handle the end-to-end lifecycle of food orders, including customer verification, order placement, payment processing, and restaurant approval.

The project heavily relies on event-driven communication to ensure loose coupling between services, utilizing enterprise-grade architectural patterns to maintain data consistency and reliability across distributed transactions.

## System Architecture and Diagrams

The following diagrams provide a visual representation of the architectural patterns, domain logic, and communication flows implemented in the Food Ordering System.

### 1. Hexagonal Architecture (Ports and Adapters)
![Clean Architecture](docs/img1.png)
This diagram illustrates the Hexagonal Architecture applied specifically to the Order Service. The Domain Layer is positioned at the core, ensuring it remains entirely stable and independent of external frameworks, databases, or UI concerns. All external interactions (REST Controllers, RDBMS, and Kafka Messaging) are treated as secondary adapters that interact with the core business logic exclusively through well-defined Input and Output Ports, strictly adhering to the Dependency Inversion Principle (DIP).

### 2. High-Level System Architecture
![System Architecture](docs/img2.png)
This high-level overview depicts the distributed nature of the system. The Order Service acts as the central Saga Coordinator. Communication between the Order, Payment, and Restaurant services is handled asynchronously via Apache Kafka. A critical component highlighted here is the Outbox Pattern: instead of publishing messages directly to Kafka, services save events in a local Outbox table within the same ACID transaction. A background Scheduler then polls this table to publish events to Kafka, guaranteeing eventual consistency and preventing data loss.

### 3. Domain-Driven Design (DDD) Logic
![Domain Logic](docs/img3.png)
This diagram details the Domain-Driven Design (DDD) model for the Order Service. It maps out the strict boundaries of the business rules by categorizing objects into Aggregates, Entities, and Value Objects. The `Order` acts as the Aggregate Root, encapsulating `OrderItem` and `Product` entities. Immutable Value Objects (such as `Money`, `TrackingId`, and `OrderStatus`) ensure data integrity. The diagram also lists the explicit Domain Events (e.g., `OrderCreatedEvent`) that are triggered upon state changes within the aggregate.

### 4. Saga Pattern and Order State Transitions
![Order State Transitions](docs/img4.png)
Focusing on the lifecycle of an order, this diagram traces the state machine managed by the Saga Coordinator. An order begins in a `PENDING` state. Based on asynchronous responses consumed from the Kafka topics (success or failure events from Payment or Restaurant services), the Order Service transitions the state forward (to `PAID` and then `APPROVED`) or triggers compensating transactions to roll back the process (transitioning to `CANCELLING` and finally `CANCELLED`).

### 5. Inter-Service Communication Flow
![Communication Flow](docs/img5.png)
This sequence diagram demonstrates the practical execution flow across the defined ports and adapters during a transaction. It visualizes how an initial HTTP request creates a Domain Event, which is pushed through an Output Port to a Kafka Publisher. The target service (e.g., Payment Service) receives this event via its Input Port, executes its local business logic, and pushes a response back through its own Output Port, completing the asynchronous communication loop.

## Architecture and Design Patterns

This system was architected with a strong emphasis on maintainability, testability, and resilience. The following core patterns are implemented throughout the project:

*   **Microservices Architecture:** The system is divided into bounded contexts (Order, Payment, Restaurant, and Customer), each operating as an independent deployable unit with its own database schema.
*   **Domain-Driven Design (DDD):** The core business logic is isolated within the domain layers of each service. Domain entities, value objects, and domain events are strictly separated from infrastructure concerns.
*   **Hexagonal Architecture (Ports and Adapters):** Each microservice follows the Hexagonal Architecture. The domain layer defines "Ports" (interfaces) for input (use cases) and output (repositories, message publishers). The outer layers "Adapters" implement these interfaces, allowing the core logic to remain completely agnostic of frameworks, databases, or messaging brokers.
*   **Saga Pattern:** Distributed transactions are managed using the Saga Pattern (orchestration). The Order Service acts as the orchestrator, coordinating the transaction state across the Payment and Restaurant services and handling compensating transactions (rollbacks) in case of failures.
*   **Outbox Pattern:** To prevent the dual-write problem (saving to the database and publishing to Kafka reliably), the Outbox Pattern is implemented. Domain events are persisted in an outbox table within the same local transaction as the business entity. A background scheduler then polls the outbox table and publishes the messages to Kafka, ensuring at-least-once delivery.

## Technology Stack

**Backend & Frameworks**
*   Java (Version 17+)
*   Spring Boot (Web, Data JPA, Validation)
*   Maven (Multi-module project management)

**Data & Messaging**
*   PostgreSQL (Relational Database)
*   Apache Kafka (Event Streaming and Messaging)
*   Apache Avro (Message serialization and schema management)
*   Confluent Schema Registry

**Infrastructure & Deployment**
*   Docker & Docker Compose
*   Kubernetes (Local deployment via YAML manifests)
*   Helm (For Confluent Kafka installation)

## System Components

The project consists of the following primary microservices:

1.  **Order Service:** The core orchestrator. Manages order creation, tracking, and coordinates the order fulfillment Saga.
2.  **Payment Service:** Manages customer credit history, credit entries, and processes payment requests and cancellations.
3.  **Restaurant Service:** Validates orders against restaurant capacity and product availability. Manages order approvals and rejections.
4.  **Customer Service:** Manages customer identities and triggers events when new customers are registered.

## Module Organization (Maven Structure)

The repository is structured as a Maven multi-module project. Each microservice is further divided into sub-modules enforcing the Hexagonal Architecture constraints:

*   `[service]-domain-core`: Contains pure Java domain logic (Entities, Value Objects, Domain Exceptions, and Domain Events). No Spring or external dependencies are allowed here.
*   `[service]-application-service`: Contains application logic, use case handlers, Saga coordinators, Outbox schedulers, and defines the Input/Output Ports.
*   `[service]-dataaccess`: The output adapter for database operations. Implements repository ports using Spring Data JPA and maps domain entities to JPA entities.
*   `[service]-messaging`: The input/output adapter for Kafka. Implements message publisher ports and contains Kafka listeners. Maps domain events to Avro models.
*   `[service]-container`: The bootstrap module. Contains the Spring Boot application class, application configuration (`application.yml`), and dependency injection wiring (Bean configurations).
*   `common`: Shared libraries containing common domain objects, exceptions, and utility classes used across all microservices.
*   `infrastructure`: Shared infrastructure configurations, including Kafka producers/consumers, Outbox implementation details, and Saga step definitions.

## API Endpoints and Payloads

The system exposes the following REST APIs to interact with the microservices.

### Customer Service

**Create a Customer**
*   **Method:** `POST`
*   **URL:** `http://localhost:8184/api/v1/customers`
*   **Headers:** `Content-Type: application/json`
*   **Payload:**
```json
{
  "customerId": "d215b5f8-0249-4dc5-89a3-51fd148cfb41",
  "username": "user_1",
  "firstName": "First",
  "lastName": "User"
}
```

### Order Service

**Create a Order**
*   **Method:** `POST`
*   **URL:** `http://localhost:8181/api/v1/orders`
*   **Headers:** `Content-Type: application/json`
*   **Payload:**
```json
{
  "customerId": "d215b5f8-0249-4dc5-89a3-51fd148cfb41",
  "restaurantId": "d215b5f8-0249-4dc5-89a3-51fd148cfb45",
  "address": {
    "street": "street_1",
    "postalCode": "1000AB",
    "city": "Amsterdam"
  },
  "price": 150.00,
  "items": [
    {
      "productId": "d215b5f8-0249-4dc5-89a3-51fd148cfb48",
      "quantity": 1,
      "price": 50.00,
      "subTotal": 50.00
    },
    {
      "productId": "d215b5f8-0249-4dc5-89a3-51fd148cfb48",
      "quantity": 2,
      "price": 50.00,
      "subTotal": 100.00
    }
  ]
}
```
**Track Order Status**
*   **Method:** `GET`
*   **URL:** `http://localhost:8181/api/v1/orders/:id`
*   **Params:** :id (`750ba6c1-d33c-4d57-b242-949c69c8b385`)
*   **Headers:** `Content-Type: application/json`

## Getting Started

### Prerequisites

Ensure the following tools are installed on your local environment:
*   Java Development Kit (JDK) 17 or higher
*   Apache Maven 3.8+
*   Docker Desktop (or equivalent)
*   Kubernetes (Minikube, Kind, or Docker Desktop K8s)
*   Helm 3+
*   Git

### Build Instructions

To compile the project, run tests, and generate the Avro classes from the schema definitions, navigate to the root directory and execute:
```bash
mvn clean install
```
Note: Ensure you compile the project before attempting to run it in your IDE, as the Avro message models are automatically generated during the Maven build phase.

### Local Infrastructure Deployment
The application is configured to run on a local Kubernetes cluster. The kubernetes directory contains all necessary deployment manifests and configuration scripts.

For detailed, step-by-step instructions on provisioning the Confluent Kafka cluster, initializing the databases, and deploying the microservices, please refer to the infrastructure guide:

Please see: ```kubernetes/README.md```

Testing
The project includes comprehensive unit and integration tests, particularly focusing on the domain logic and Saga coordination.

To execute the test suite:

```
mvn test
```
