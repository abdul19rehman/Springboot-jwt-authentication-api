# Spring Boot JWT Authentication API

A secure REST API built with **Spring Boot**, **Spring Security**, and **JWT** to demonstrate authentication, authorization, and role-based access control.  
This project implements **Access Tokens & Refresh Tokens** with custom filters, following modern API security practices.

---

## 🚀 Features
- User authentication with **JWT Access & Refresh Tokens**
- Role-based authorization (USER, ADMIN, MANAGER, SUPER_ADMIN)
- Stateless session handling
- User & Role management (CRUD operations)
- Database integration with **Spring Data JPA & MySQL**
- API testing with **Postman**

---

## 🛠️ Tech Stack
- **Backend**: Spring Boot, Spring Security, Spring Data JPA, JWT
- **Database**: MySQL
- **Build Tool**: Maven
- **Testing**: Postman
- **Language**: Java 17+

---

## 📂 Project Structure
src/main/java/io/getarrays/userservice
-│── Controller # REST Controllers
│── Domain # Entities (User, Role)
│── Repository # Spring Data JPA Repositories
│── Security # SecurityConfig & JWT Filters
│── Service # Business logic & UserService implementation
│── UserserviceApplication.java

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the Repository
git clone https://github.com/your-username/springboot-jwt-authentication-api.git
cd springboot-jwt-authentication-api

### 2️⃣ Configure Database

Update your application.properties with MySQL credentials:

