# **Spring Boot CRUD Basic**

A **basic Spring Boot CRUD application** built using **Spring Boot**, **Spring Data JPA**, and **MySQL**.  
This project is intended for learning and practicing RESTful APIs with a clean layered architecture.

---

## **🚀 Technologies Used**

- Java  
- Spring Boot  
- Spring Data JPA  
- Hibernate  
- MySQL  
- Lombok  
- Maven  
- Postman  

---

## **📁 Project Structure**
src/main/java/com/example/demo
- ├── Controller        # REST Controllers
- ├── Service           # Business Logic
- ├── Repository        # JPA Repositories
- ├── Model             # Entity Classes
- └── DemoApplication.java




---

## **⚙️ Database Configuration**

### **MySQL Setup**

Create a database:

```sql
CREATE DATABASE crud_db;
spring.datasource.url=jdbc:mysql://localhost:3306/crud_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

    server.port=8080
```
Ensure MySQL is running before starting the application

## ▶️ How to Run the Project
 1. Clone the repository
   git clone https://github.com/avinash-2401/spring-boot-crud-basic.git

2. Open the project in IntelliJ IDEA or Eclipse

3. Configure MySQL credentials in application.properties

4. Run the application
   mvn spring-boot:run

5. Test APIs using Postman

## 📌REST API Endpoints (General)
| Resource   | Method | Endpoint                | Description           |
| ---------- | ------ | ----------------------- | --------------------- |
| {resource} | POST   | /api/v1/{resource}      | Create a new resource |
| {resource} | GET    | /api/v1/{resource}      | Get all resources     |
| {resource} | GET    | /api/v1/{resource}/{id} | Get resource by ID    |
| {resource} | PUT    | /api/v1/{resource}/{id} | Update resource       |
| {resource} | DELETE | /api/v1/{resource}/{id} | Delete resource       |


## ✅ Features
- Basic CRUD operations
- RESTful APIs
- Spring Data JPA
- MySQL integration
- Clean layered architecture
- Beginner-friendly codebase

## 🔮Future Enhancements

- DTOs & Validation
- lobal Exception Handling
- Pagination & Sorting
- Swagger (OpenAPI)
- Spring Security

## 👨‍💻 Author
### Avinash - Java Backend Developer
GitHub: https://github.com/avinash-2401

