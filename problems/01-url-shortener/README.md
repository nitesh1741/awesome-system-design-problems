# Design a URL Shortener (TinyURL)

## 🎯 Problem Statement
Design a service that takes a long URL (e.g., `https://www.example.com/some/very/long/path`) and converts it into a shorter, more manageable URL (e.g., `http://tiny.url/AbCd12`). When a user accesses the short URL, they should be redirected to the original long URL.

## 📝 Requirements

### Functional Requirements
1.  **Shorten URL**: Given a long URL, the service should generate a unique short alias.
2.  **Redirection**: Given a short alias, the service should redirect the user to the original long URL.
3.  **Custom Alias (Optional)**: Users should be able to specify a custom short alias for their URL.
4.  **Expiry (Optional)**: Users should be able to specify an expiration time for the short URL.

### Non-Functional Requirements
1.  **High Availability**: The system should be up and running 99.9% of the time.
2.  **Low Latency**: URL redirection should happen in milliseconds.
3.  **Scalability**: The system should be able to handle millions of requests per second.
4.  **Durability**: Shortened URLs should persist until they expire (if applicable).

## 🏗️ High-Level Design

### API Design
*   **POST /api/v1/shorten**
    *   Input: `{ "longUrl": "..." }`
    *   Output: `{ "shortUrl": "http://tiny.url/..." }`
*   **GET /{shortAlias}**
    *   Input: `shortAlias` (path parameter)
    *   Output: HTTP 301/302 Redirect to `longUrl`.

### Database Design
We need a simple mapping from `ShortAlias` -> `LongURL`. A NoSQL store (like DynamoDB or Cassandra) or a relational DB (PostgreSQL) can be used. Since the data is key-value in nature and read-heavy, a NoSQL store is often preferred for scale, but RDBMS is easier for consistency and counters.

**Schema (Concept):**
| Column | Type | Description |
|---|---|---|
| id | BigInt | Primary Key (Auto Increment) |
| short_alias | String | Unique Index (Base62 encoded ID) |
| long_url | String | The original URL |
| created_at | Timestamp | Creation time |

## 🔑 Key Challenges & Solutions

### 1. Generating Short Aliases
How do we generate a unique, short string?
*   **Method A: Hashing (MD5/SHA256)**: Hash the long URL.
    *   *Pros*: Deterministic (same URL -> same hash).
    *   *Cons*: Collisions possible (different URLs -> same hash), output is too long (needs truncation), truncation increases collision risk.
*   **Method B: ID Generation & Base62 Encoding**: Use a unique integer ID (database auto-increment or distributed ID generator like Snowflake) and convert it to Base62 (`[a-z, A-Z, 0-9]`).
    *   *Pros*: Guaranteed uniqueness, short length.
    *   *Cons*: Requires coordination for ID generation.

**Selected Approach**: We will use **ID Generation + Base62**. It's simple and scalable.
Example: ID `100` -> Base62 `1C`.

### 2. Redirect Type: 301 vs 302
*   **301 Moved Permanently**: The browser caches the redirection. Future requests go directly to the long URL, bypassing our service. Good for reducing load, bad for analytics.
*   **302 Found (Temporary)**: The browser always hits our service first. Good for analytics, higher load on service.

**Choice**: Use **302** if analytics are important; **301** if reducing server load is paramount.

## 💻 Implementation (Java)

The provided code implements a simple in-memory version of the URL shortener using the **Base62 Encoding** strategy.

### Core Components
1.  **`UrlShortenerService`**: Main service class handling shortening and retrieval.
2.  **`KeyGenerator`**: Helper utility for Base62 encoding/decoding.

### How to Run
```bash
javac *.java
java Main
```
