# Design a Chat Application (WhatsApp/Telegram)

## 🎯 Problem Statement
Design a real-time messaging application like WhatsApp or Telegram that supports one-on-one and group chats.

## 📝 Requirements

### Functional Requirements
1.  **One-on-One Chat**: Send and receive messages in real-time.
2.  **Online Status**: See if a user is online.
3.  **Message History**: Load previous messages.
4.  **Sent/Delivered/Read Receipts**: Track message status.

### Non-Functional Requirements
1.  **Low Latency**: Real-time delivery.
2.  **Consistency**: Messages should be ordered correctly.
3.  **Availability**: The system should be highly available.

## 🏗️ High-Level Design

### Communication Protocol
*   **HTTP**: Good for sign-up, profile updates, fetching history. Bad for real-time messages (polling is inefficient).
*   **WebSockets**: Persistent, bi-directional connection. Ideal for chat.

### Architecture Components
1.  **Chat Service (WebSocket Server)**: Maintains connections with online users. Routes messages.
2.  **Presence Service**: Tracks who is online (Heartbeat mechanism). Uses Redis/DynamoDB.
3.  **Message Store**: Stores chat history.
    *   **Cassandra/HBase**: Best for write-heavy workloads and time-series data (Chat logs).
    *   **RDBMS**: Good for user profiles and group metadata.
4.  **Push Notification Service**: If user is offline, send Push Notification (FCM/APNS).

### Message Flow (User A -> User B)
1.  User A sends message via WebSocket to Chat Server 1.
2.  Chat Server 1 persists message to DB (status: SENT).
3.  Chat Server 1 asks Presence Service: "Where is User B?"
4.  If User B is connected to Chat Server 2:
    *   Chat Server 1 forwards message to Chat Server 2 (via Pub/Sub like Redis/Kafka).
    *   Chat Server 2 pushes to User B via WebSocket.
5.  If User B is offline:
    *   Trigger Push Notification.

## 💻 Implementation (Java)

We will simulate a **WebSocket-like** interaction using basic Java Sockets (Server/Client) or just an in-memory event bus to keep it simple and focused on logic. Given the complexity of raw Sockets in a single file demo, we will model the **Pub/Sub** mechanism for message routing.

### Core Components
1.  **`ChatServer`**: The central hub managing users.
2.  **`UserSession`**: Represents a connected user.
3.  **`Message`**: The data payload.

### How to Run
```bash
javac *.java
java Main
```
