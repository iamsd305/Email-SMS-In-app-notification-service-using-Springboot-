# Notification Service – Spring Boot + RabbitMQ + Oracle

A backend microservice built during my internship at Shadowfax Technologies.  
It sends Email / SMS / In-App notifications using an asynchronous RabbitMQ-based pipeline.

## Tech Stack
- Java, Spring Boot
- Spring Web, Spring Data JPA
- Oracle Database
- RabbitMQ
- Maven

## Architecture (High Level)
1. Client sends a `NotificationRequest` to `POST /api/notifications`.
2. `NotificationController` forwards the request to `NotificationService`.
3. `NotificationService`:
    - Validates request
    - Persists `Notification` entity using `NotificationRepository`
    - Publishes a message to RabbitMQ (exchange + routing key).
4. A separate worker service consumes the queue and actually sends Email/SMS/In-App.

## Project Structure
- `controller/` – REST endpoints
- `service/` – business logic and RabbitMQ publishing
- `repository/` – JPA repository for Oracle DB
- `entity/` – `Notification`, `NotificationType`
- `config/` – `RabbitMQConfig` (exchange, queue, bindings)
- `dto/` – request/response DTOs

## Example Request
```json
POST /api/notifications
{
  "recipient": "user@example.com",
  "type": "EMAIL",
  "message": "Your order has been shipped!"
}
```

## How to Run
1. Configure Oracle DB and RabbitMQ in `application.properties`:
2. Run the service

