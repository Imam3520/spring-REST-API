# Spring Boot REST API Fundamentals

This project is built with **Spring Boot** to practice and understand the core concepts of building REST APIs.  
It focuses on the complete flow of a Spring Boot application — from the **database layer to the API layer** — and is designed for **learning purposes**.

---

## 🔑 Features  

- **Entity & DTOs** – Separation of persistence models and data transfer objects.  
- **Controller Layer** – REST endpoints for CRUD operations.  
- **Service Layer** – Business logic implementation.  
- **Repository Layer** – Database access using Spring Data JPA.  
- **Validation** – Request validation with annotations.  
- **Exception Handling** – Centralized error handling for cleaner APIs.  
- **REST Principles** – Proper use of HTTP methods and status codes.  
- **Spring Security** – Securing endpoints with authentication and authorization.  
- **JWT Authentication** – Stateless auth with Access Token & Refresh Token.  

---

## ⚙️ Tech Stack  

- Java 17+  
- Spring Boot  
- Spring Data JPA  
- Hibernate  
- H2 / MySQL (configurable)  
- Spring Security  
- JWT (JSON Web Tokens)  
- Lombok (installed externally)  
- Maven  

---

## 🚀 Getting Started  

1. Clone or download the repository.  
2. Open **Eclipse IDE** → `File` → `Import` → `Existing Maven Projects`.  
3. Select the project folder and finish import.  
4. Make sure **Lombok** is installed (added externally to your project using the command line).  
   - If not installed, download `lombok.jar` and run it with:  
     ```bash
     java -jar lombok.jar
     ```
   - Then integrate it with Eclipse.  
5. Run the project directly from Eclipse (`Run As → Spring Boot App`).  
6. Once the app starts, check the **Console/Output tab** in Eclipse for the running port (default: **8080**).

---

## 🧪 API Testing with Postman  

The APIs were tested using **Postman** by manually entering the endpoints and adding authentication headers.  

- Open Postman.  
- Enter the API URL (e.g., `http://localhost:8080/api/...`).  
- Select the HTTP method (**GET, POST, PUT, DELETE**).  
- For secured endpoints, go to the **Headers** tab and add:  

  | Key           | Value                         |  
  |---------------|-------------------------------|  
  | Authorization | Bearer <your-jwt-token-here>  |  

Example Flow:  
1. `POST http://localhost:8080/auth/login` → Get a JWT token  
2. Copy the JWT token from the response  
3. For any secured API (e.g., `GET http://localhost:8080/api/users`), add a header:  
