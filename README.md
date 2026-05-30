# Spring Cloud, Docker & RabbitMQ Microservices

A scalable, resilient, and fault-tolerant microservices architecture designed to process credit evaluations and card issuance requests. This project demonstrates the practical implementation of both synchronous service-to-service communication and asynchronous event-driven patterns in a containerized cloud-native environment.

---

## 🏗️ System Architecture & Ecosystem

The ecosystem is built using **Spring Boot**, **Spring Cloud**, **Docker**, and **RabbitMQ**. All components live inside the same isolated Docker network (`msnetwork`), allowing seamless communication using container hostnames.



### Core Components:
* **`ms-eureka` (Service Registry):** The central nervous system where all microservices register themselves, allowing dynamic discovery.
* **`ms-gateway` (API Gateway):** The single entry point for all client requests, routing traffic dynamically to available services via Eureka.
* **`ms-clientes` (Client Management):** Manages customer profiles and financial data.
* **`ms-cartoes` (Card Management):** Handles available credit cards, limits, and customer card ownership.
* **`ms-avaliadorcredito` (Credit Evaluator - Core Orchestrator):** The brain of the business logic. It orchestrates síncronous HTTP requests to fetch client/card data and dispatches async issuance events.
* **`rabbitmq` (Message Broker):** Handles asynchronous queueing for decoupled, reliable, and fault-tolerant card issuance processing.

---

## 🛠️ Tech Stack & Tools

* **Java 17** / **Spring Boot 3.x**
* **Spring Cloud** (Eureka Server, OpenFeign, Gateway)
* **RabbitMQ** (AMQP Broker with Management Plugin)
* **Docker** & **Docker Compose**
* **Postman** (For API Integration Testing)

---

## 💡 Key Architectural Takeaways (Why Decoupling Matters)

During the development of this infrastructure, a major milestone was reached regarding **architectural resilience**:

1.  **The Monolithic Danger:** Initially, tight coupling via synchronous HTTP calls (`OpenFeign`) meant that a failure or misconfiguration in one service (`ms-avaliadorcredito`) could cause a cascading error (HTTP 500) across the entire platform. 
2.  **The Event-Driven Solution:** By introducing **RabbitMQ**, the system achieves true temporal decoupling. For asynchronous operations (like card issuance requests), the system simply publishes a message to the broker. If consumer services are temporarily unstable or undergoing maintenance, the broker guarantees delivery, preventing system-wide downtime.

---

## 🚀 How to Run the Environment

### Prerequisites
* Windows 11 with **Git Bash** (or Unix-based terminal)
* **Docker Desktop** installed and running
* **Maven** (or use the provided `./mvnw` wrapper)

### 1. Build the Microservices
Navigate into each microservice directory (`ms-clientes`, `ms-cartoes`, `ms-avaliadorcredito`, `ms-gateway`, `ms-eureka`) and package the applications into `.jar` files:
```bash
./mvnw clean package -DskipTests
