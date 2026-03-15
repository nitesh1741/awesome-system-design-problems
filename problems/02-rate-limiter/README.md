# Design an API Rate Limiter

## 🎯 Problem Statement
Design a rate limiter to throttle the number of requests a user (or IP address) can send to an API within a specific time window. This is critical for protecting services from DoS attacks, scraping, and overuse.

## 📝 Requirements

### Functional Requirements
1.  **Limit Requests**: Allow a user to send `X` requests per `Y` seconds (e.g., 10 requests per second).
2.  **Reject Excess**: If the limit is exceeded, return an HTTP 429 (Too Many Requests) error.
3.  **Configurable**: Different limits for different users or APIs.

### Non-Functional Requirements
1.  **Low Latency**: The rate limiter check should be extremely fast (< 5ms).
2.  **Accuracy**: The counting should be reasonably accurate.
3.  **Scalability**: Support distributed environments (multiple servers behind a load balancer).

## 🏗️ High-Level Design

### Where to place the Rate Limiter?
1.  **Client-side**: Unreliable, easily bypassed.
2.  **Server-side**: Middleware inside the application.
3.  **Gateway**: A dedicated API Gateway (Nginx, Kong, Zuul) in front of the servers.

**Choice**: We will design a **Middleware/Gateway** component.

### Algorithms
1.  **Token Bucket**:
    *   A bucket holds `N` tokens. Refills at rate `R`.
    *   Request consumes 1 token. If empty, reject.
    *   *Pros*: Allows bursts of traffic. Memory efficient.
2.  **Leaky Bucket**:
    *   Requests enter a queue. Processed at a constant rate.
    *   If queue full, reject.
    *   *Pros*: Smooths out bursts.
3.  **Fixed Window Counter**:
    *   Count requests in `[10:00, 10:01)`. Reset at `10:01`.
    *   *Cons*: Spike at window edges (e.g., 10 reqs at 10:00:59 and 10 at 10:01:01 -> 20 reqs in 2s).
4.  **Sliding Window Log**:
    *   Store timestamp of every request. Count valid timestamps.
    *   *Cons*: High memory usage.

**Selected Approach**: **Token Bucket**. It's standard, memory-efficient, and allows bursts.

### Distributed Design (Redis)
In a distributed system, local memory isn't enough (User A might hit Server 1 then Server 2).
We need a shared store like **Redis**.
*   **Key**: `user_id`
*   **Value**: `{ "tokens": 5, "last_refill": 1627849200 }`
*   **Logic**:
    1.  Get key from Redis.
    2.  Calculate refill based on `(now - last_refill) * rate`.
    3.  Cap tokens at `max_capacity`.
    4.  If `tokens >= 1`, decrement and update Redis. Allow.
    5.  Else, Reject.
*   **Race Conditions**: Use **Lua Scripts** in Redis to make the "Get-Refill-Decrement-Set" operation atomic.

## 💻 Implementation (Java)

We will implement a thread-safe **Token Bucket** algorithm suitable for a single-server environment.

### Core Components
1.  **`RateLimiter`**: Interface defining `allowRequest(clientId)`.
2.  **`TokenBucket`**: Class managing tokens for a specific client.
3.  **`TokenBucketRateLimiter`**: Concrete implementation managing multiple buckets.

### How to Run
```bash
javac *.java
java Main
```
