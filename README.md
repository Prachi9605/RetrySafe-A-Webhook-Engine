# RetrySafe – A Webhook Reliability Engine

**Building a reliable system for delivering, tracking, and recovering failed webhook events.**

## Overview

RetrySafe is a backend-focused project designed to improve the reliability of webhook communication between applications.

Webhooks allow one application to automatically send event notifications to another application. However, network failures, server downtime, and temporary errors can cause webhook delivery failures.

RetrySafe aims to address these challenges through reliable event processing, automated retry mechanisms, failure tracking, and delivery monitoring.

## Problem Statement

Traditional webhook implementations may fail to handle:

- Temporary network failures.
- Unavailable destination servers.
- Repeated event delivery.
- Failed delivery tracking.
- Recovery of unsuccessful events.

RetrySafe aims to provide a structured solution to these reliability challenges.

## Planned Features

- **Webhook Endpoint Management:** Register and manage destination URLs.
- **Event Management:** Accept and store incoming webhook events.
- **Automatic Retry:** Retry failed deliveries using configurable retry strategies.
- **Exponential Backoff:** Increase waiting time between retry attempts.
- **Idempotency:** Prevent duplicate event processing.
- **Dead Letter Queue (DLQ):** Store events that exceed the retry limit.
- **Delivery Monitoring:** Track event status and delivery attempts.
- **Dashboard:** View event activity and delivery statistics.

## Technology Stack

| Component | Technology |
|---|---|
| Backend | Java, Spring Boot |
| Database | PostgreSQL |
| ORM | Spring Data JPA, Hibernate |
| Frontend | React (planned) |
| Caching / Queue Support | Redis (planned) |
| Testing | JUnit, Testcontainers (planned) |
| Containerization | Docker (planned) |
| Version Control | Git and GitHub |

## Current Development Status

**Phase 1 – Backend Foundation**

- Spring Boot application initialized.
- PostgreSQL database configured.
- Database connectivity established.
- `WebhookEndpoint` entity created.
- `Event` entity created.
- GitHub repository configured.

The project is currently under active development. Core event-processing and webhook-delivery functionality are still being implemented.

## Project Roadmap

| Phase | Planned Work |
|---|---|
| Phase 1 | Backend and database foundation |
| Phase 2 | Repository layer and event APIs |
| Phase 3 | Webhook delivery mechanism |
| Phase 4 | Retry and exponential backoff |
| Phase 5 | Idempotency and Dead Letter Queue |
| Phase 6 | Monitoring dashboard |
| Phase 7 | Testing, Docker and deployment |

## Getting Started

### Prerequisites

- Java Development Kit
- PostgreSQL
- Git

### Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/Prachi9605/RetrySafe-A-Webhook-Engine.git
   ```

2. Create a PostgreSQL database named `retrysafe`.

3. Configure the database password using the `DB_PASSWORD` environment variable.

4. Navigate to the backend directory:

   ```bash
   cd backend
   ```

5. Start the Spring Boot application on Windows:

   ```cmd
   set DB_PASSWORD=your_postgresql_password
   mvnw.cmd spring-boot:run
   ```

## Project Structure

```text
RetrySafe-A-Webhook-Engine/
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/retrysafe/backend/
│   │   │   │   ├── entity/
│   │   │   │   ├── repository/
│   │   │   │   ├── service/
│   │   │   │   └── controller/
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   └── pom.xml
│
├── .gitignore
└── README.md
```

## Project Objective

The objective of RetrySafe is to develop a reliable, maintainable, and scalable webhook processing system that demonstrates backend engineering concepts and practical software development skills.

**Status:** Under Development
