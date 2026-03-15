# 🚀 Awesome System Design Problems

[![Java Version](https://img.shields.io/badge/Java-17%2B-orange.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)
[![Maintenance](https://img.shields.io/badge/Maintained%3F-yes-green.svg)](https://GitHub.com/Naereen/StrapDown.js/graphs/commit-activity)
[![System Design](https://img.shields.io/badge/Skill-System%20Design-red.svg)](#)

A curated collection of essential system design challenges for software engineers, featuring deep-dive documentation and reference implementations in **Java**.

---

## 📖 Table of Contents
- [🌟 Introduction](#-introduction)
- [📂 Repository Structure](#-repository-structure)
- [📚 Problem Index](#-problem-index)
- [🛠️ Tech Stack](#-tech-stack)
- [🚀 Getting Started](#-getting-started)
- [📖 Learning Path & Resources](#-learning-path--resources)
- [🤝 Contributing](#-contributing)
- [📝 License](#-license)

---

## 🌟 Introduction

System design is the art of building scalable, reliable, and maintainable software systems. This repository serves as a practical playground for engineers to transition from **"How to code?"** to **"How to architect?"**.

Each problem is carefully selected to cover fundamental concepts of distributed systems, including:
- **Scalability**: Vertical vs. Horizontal scaling.
- **Availability**: SLOs, SLAs, and High-Availability patterns.
- **Consistency**: ACID vs. BASE, CAP Theorem.
- **Reliability**: Fault tolerance and error handling.

---

## 📂 Repository Structure

```bash
.
├── README.md               # Central directory & index
├── problems/               # Curated problems
│   ├── 01-url-shortener/   # Problem folder
│   │   ├── README.md       # Detailed architectural breakdown
│   │   ├── Main.java       # Entry point
│   │   └── ...             # Java implementations
│   └── ...
└── .gitignore
```

---

## 📚 Problem Index

| # | Problem | Concept | Level | Key Patterns |
|:---:|:---|:---|:---:|:---|
| **01** | [**URL Shortener (TinyURL)**](./problems/01-url-shortener) | Scalability | 🟢 | Base62, Collision Handling, Redirects |
| **02** | [**API Rate Limiter**](./problems/02-rate-limiter) | Security/Traffic | 🟡 | Token Bucket, Sliding Window, Redis-sync |
| **03** | [**Distributed Cache**](./problems/03-distributed-cache) | Storage | 🔴 | Consistent Hashing, Virtual Nodes, Partitioning |
| **04** | [**Notification System**](./problems/04-notification-system) | Decoupling | 🟡 | Message Queues, Pub/Sub, Workers |
| **05** | [**Real-time Chat App**](./problems/05-chat-application) | Real-time | 🔴 | WebSockets, Presence, Data Persistence |

---

## 🛠️ Tech Stack

- **Language**: [Java 17+](https://www.java.com/)
- **Concepts**: Multithreading, Concurrent Data Structures, Networking, Hashing.
- **Focus**: Pure logic and architecture (Minimal external library dependency).

---

## 🚀 Getting Started

To explore a problem and run the Java demonstration:

1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-username/awesome-system-design-problems.git
   cd awesome-system-design-problems
   ```

2. **Navigate to a problem**:
   ```bash
   cd problems/01-url-shortener
   ```

3. **Read the Architecture**:
   Open `README.md` to understand the design requirements and trade-offs.

4. **Run the Code**:
   ```bash
   # Compile
   javac *.java
   
   # Run
   java Main
   ```

---

## 📖 Learning Path & Resources

### The "Must-Reads"
- 📘 **Designing Data-Intensive Applications** - *Martin Kleppmann*
- 📘 **System Design Interview** - *Alex Xu*
- 📘 **Site Reliability Engineering (SRE) Book** - *Google*

### Essential Concepts
- [ ] **CAP Theorem**: Consistency, Availability, Partition Tolerance.
- [ ] **Load Balancing**: Round Robin, Least Connections, Consistent Hashing.
- [ ] **Caching**: Eviction policies (LRU, LFU), Write-through, Write-back.
- [ ] **Databases**: SQL vs. NoSQL, Replication, Sharding.

---

## 🤝 Contributing

We welcome contributions!
1. Fork the project.
2. Create your feature branch (`git checkout -b feature/NewProblem`).
3. Commit your changes (`git commit -m 'Add NewProblem'`).
4. Push to the branch (`git push origin feature/NewProblem`).
5. Open a Pull Request.

---

## 📝 License

Distributed under the **MIT License**. See `LICENSE` for more information.

---
<p align="center">
  <i>"Architecture is the art of making trade-offs."</i>
</p>
