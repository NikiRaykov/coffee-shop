# ☕ Coffee Shop — Spring Project

A simple **Coffee Shop order management** web app built with **Spring Boot**, **Thymeleaf**, and **Spring Data JPA**.  
Users can register/login, add orders, view active orders, and mark them as “ready”.

---

## ✨ Features

### 👤 Authentication (Session-based)
- Register new users
- Login / Logout
- Logged-in user stored in session (`CurrentUser`)

### 🧾 Orders
- Add new order (name, price, time, category, description)
- View all active orders sorted by **price (DESC)**
- See total preparation time (sum of all order category times)
- Mark an order as “ready” (removes it from DB)

### 🏷️ Categories (Auto seeded)
On application start, categories are seeded if the table is empty:
- Coffee (2 min)
- Cake (10 min)
- Drink (1 min)
- Other (5 min)

---

## 🧰 Tech Stack

- Java 17
- Spring Boot
- Spring MVC
- Thymeleaf
- Spring Data JPA (Hibernate)
- MySQL
- ModelMapper
- Gradle

---

## 🚀 Getting Started

### 1) Prerequisites
Make sure you have:
- **Java 17**
- **MySQL** running locally
- (Optional) IntelliJ IDEA

### 2) Database Setup
By default, the app expects:

- DB URL: `jdbc:mysql://localhost:3306/coffee-shop?useSSL=false&createDatabaseIfNotExist=true`
- User: `root`
- Pass: `1234`

You can change these in:

`src/main/resources/application.properties`

> The database will be created automatically if it doesn’t exist (`createDatabaseIfNotExist=true`).

### 3) Run the app
Using Gradle wrapper:

```bash
# macOS / Linux
./gradlew bootRun

Then open:

http://localhost:8080
