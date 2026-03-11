<h1 align="center">⚡ InstantUsername</h1>

<h4 align="center">
A Real-Time Username Availability Checker
</h4>

<h4 align="center">
Instantly check whether a username is available and get alternative suggestions — powered by efficient hash table lookups.
</h4>

<p align="center">

<img src="https://img.shields.io/badge/Language-Java-orange"/>
<img src="https://img.shields.io/badge/Data%20Structure-HashMap-blue"/>
<img src="https://img.shields.io/badge/Status-Active-brightgreen"/>
<img src="https://img.shields.io/badge/Project-Type%20DSA-lightgrey"/>
<img src="https://img.shields.io/badge/License-MIT-green"/>

</p>

---

## 📌 Overview

#### **InstantUsername** is a simple system that simulates how platforms like **Twitter, Instagram, and gaming services** check whether a username is available during registration.

#### The system performs **O(1) username lookups** using hash tables and provides **alternative username suggestions** when a requested username is already taken.

---

## 🚀 Features

✔ Instant **username availability check**  
✔ **O(1)** lookup using HashMap  
✔ Alternative username suggestions  
✔ Username attempt frequency tracking  
✔ Detection of most attempted usernames  

---

## 🧠 Core Concepts Demonstrated

This project demonstrates several fundamental **Data Structures concepts**:  

| Concept                    | Description                        |
| -------------------------- | ---------------------------------- |
| Hash Tables                | Used for instant username lookup   |
| O(1) Lookup                | Achieved via HashMap               |
| Collision Handling         | Managed internally by Java HashMap |
| Frequency Counting         | Tracks popular username attempts   |
| Basic Recommendation Logic | Generates similar usernames        |

---

## ⚙️ System Design

The system uses **two HashMaps**.  

### 1️⃣ Username Database

Stores registered usernames.

```
username → userId
```

Example:

```
john_doe → 101
alice → 102
admin → 1
```

This allows **instant username lookup**.

---

### 2️⃣ Attempt Tracking System

Tracks how often users try certain usernames.

```
username → attemptCount
```

Example:

```
admin → 10543 attempts
john → 2400 attempts
```

This helps identify **popular usernames**.

---

## 🧪 Example Run

### Input

```
Enter username to check:
john_doe
```

### Output

```
Username already taken.

Suggested usernames:

john_doe1
john_doe2
john_doe3
john.doe

Most attempted username:
john_doe (1 attempts)
```

---

## 📂 Project Structure

```
InstantUsername
│
├── src
│   └── main
│       └── java
│           ├── Main.java
│           ├── UsernameChecker.java
│           └── UsernameSuggester.java
│
├── README.md
└── .gitignore
```

---

## 💻 Running the Project

### Compile

```
javac src/main/java/*.java
```

### Run

```
java -cp src/main/java Main
```

---

## 📊 Real-World Applications

This system models username checking used in:

📱 Social media platforms  
🎮 Gaming platforms  
📧 Email services  
🌐 Online communities  

---

## 🛠 Technologies Used

| Technology | Purpose                      |
| ---------- | ---------------------------- |
| Java       | Core programming language    |
| HashMap    | Username lookup and tracking |
| CLI        | User interaction             |

---

## 🚧 Future Roadmap

This project will evolve **phase by phase** to simulate a real scalable system.

---

## 🟢 Phase 1 — Basic System (Current)

✔ Username availability check  
✔ HashMap based lookup  
✔ Username suggestions  
✔ Attempt tracking  

---

## 🟡 Phase 2 — Smarter Username Suggestions

Planned improvements:

• Intelligent number generation  
• Character replacement suggestions  
• Case variation suggestions  

Example:

```
john_doe
johnDoe
john_doe01
john_doe123
```

---

## 🔵 Phase 3 — High Performance System

Enhancing the system to handle heavy traffic.

Planned upgrades:

⚡ ConcurrentHashMap  
⚡ Multi-thread simulation  
⚡ Handle **1000+ username checks per second**  

---

## 🟣 Phase 4 — Advanced Suggestion Engine

Introducing smarter recommendation algorithms.

Planned improvements:

🧠 Trie-based username suggestions  
🧠 Similarity ranking  
🧠 Pattern-based username generation  

---

## 🔴 Phase 5 — Production Backend API

Converting the system into a real backend service.

Planned upgrades:

🌐 Spring Boot REST API  
🌐 JSON responses  
🌐 Real-time username validation endpoints  

Example API:

```
GET /check-username?username=john_doe
```

---

## 👨‍💻 Author

**Nishant Ranjan**

B.Tech CSE  
SRM Institute of Science and Technology  

Interests:

Backend Development  
System Design  
Data Structures  
Scalable Systems  

---

## ⭐ Support

If you like this project:

⭐ Star the repository  
🍴 Fork it and build your own version  
🚀 Follow the roadmap improvements  
