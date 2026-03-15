# Design a Distributed Cache (Consistent Hashing)

## 🎯 Problem Statement
Design a distributed key-value store (like Memcached or Redis Cluster) that partitions data across multiple servers. The system must handle the addition and removal of servers with minimal data movement.

## 📝 Requirements

### Functional Requirements
1.  **Put(Key, Value)**: Store a value.
2.  **Get(Key)**: Retrieve a value.
3.  **Scalability**: Add/Remove nodes dynamically.

### Non-Functional Requirements
1.  **High Availability**: If a node fails, data should be rebalanced (or replicas used).
2.  **Minimal Data Movement**: Adding a node shouldn't require re-shuffling all keys.
3.  **Load Balancing**: Keys should be distributed evenly.

## 🏗️ High-Level Design

### Why not `hash(key) % N`?
*   **Scenario**: 4 servers. Key `abc` hashes to 10. `10 % 4 = 2` (Server 2).
*   **Event**: Server 3 goes down. `N` becomes 3.
*   **Result**: `10 % 3 = 1` (Server 1).
*   **Impact**: Nearly **100% of keys** move to a different server. The cache is flushed, db is hammered.

### Solution: Consistent Hashing
1.  **Hash Space**: Treat the hash range (e.g., 0 to 2^32 - 1) as a ring.
2.  **Placement**: Hash servers onto the ring.
3.  **Data Partitioning**: Hash the key onto the ring. Move clockwise to find the first server.
4.  **Virtual Nodes**: To avoid "hot spots" (uneven distribution), map each physical server to multiple points (virtual nodes) on the ring.

### Data Replication (Optional for this scope)
Store key on `Server[i]`, `Server[i+1]`, and `Server[i+2]` for redundancy.

## 💻 Implementation (Java)

We will implement a **Consistent Hash Ring** with Virtual Nodes.

### Core Components
1.  **`HashRing`**: The core data structure (TreeMap) managing the ring.
2.  **`CacheNode`**: Represents a physical server.
3.  **`DistributedCache`**: The client interface.

### How to Run
```bash
javac *.java
java Main
```
