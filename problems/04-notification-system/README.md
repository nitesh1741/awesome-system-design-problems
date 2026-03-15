# Design a Notification System

## 🎯 Problem Statement
Design a scalable notification system capable of sending millions of notifications per day across different channels (Email, SMS, Push Notifications).

## 📝 Requirements

### Functional Requirements
1.  **Send Notification**: Support sending messages to a user via Email, SMS, or Push.
2.  **Bulk Send**: Support broadcasting messages to a large group of users.
3.  **Prioritization**: OTPs should have higher priority than marketing emails.
4.  **Tracking**: Track the status of notifications (Sent, Failed, Read).

### Non-Functional Requirements
1.  **Reliability**: Notifications must not be lost.
2.  **Scalability**: Handle spikes in traffic.
3.  **Decoupling**: The sender shouldn't block waiting for the notification to be delivered.

## 🏗️ High-Level Design

### Architecture Components
1.  **Notification Service**: Exposes APIs to internal services. Validates requests.
2.  **Message Queue (Kafka/RabbitMQ)**: Buffers requests to decouple components and handle bursts. We can have separate queues for different priorities (High, Low) or channels (Email, SMS).
3.  **Workers**: Consumers that pull messages from queues and call third-party providers.
4.  **Third-Party Providers**: SendGrid (Email), Twilio (SMS), FCM/APNS (Push).
5.  **Database**: Stores notification logs and user preferences (opt-outs).

### Workflow
1.  Service A calls `POST /send`.
2.  Notification Service validates input and pushes event to `NotificationQueue`.
3.  `EmailWorker` picks up the event.
4.  `EmailWorker` calls SendGrid API.
5.  If success, update DB status to `SENT`.
6.  If fail, push to `RetryQueue` (with exponential backoff).

## 💻 Implementation (Java)

We will simulate the **Producer-Consumer** pattern using Java's `BlockingQueue`.

### Core Components
1.  **`NotificationRequest`**: POJO containing message details.
2.  **`NotificationService`**: Producer that accepts requests.
3.  **`NotificationWorker`**: Consumer that processes requests.
4.  **`Main`**: Runs the system.

### How to Run
```bash
javac *.java
java Main
```
