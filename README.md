# Smart Campus Service & Maintenance Management System

Starter full-stack CRUD project using Java 17, Spring Boot 3, Spring Data JPA, MySQL, HTML, CSS and JavaScript.

## 1. Requirements
- JDK 17+
- Maven 3.8+
- MySQL 8+
- IntelliJ IDEA or Eclipse
- Postman (optional, for API testing)

## 2. Database setup
1. Start MySQL.
2. Open `src/main/resources/application.properties`.
3. Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.
4. The application creates `campus_maintenance_db` and tables automatically through Hibernate. `database/schema.sql` is also included.

## 3. Run backend
From the project root:
```bash
mvn spring-boot:run
```
Backend: `http://localhost:8080`

## 4. Run frontend
Open `frontend/index.html` in a browser. The page connects to the backend at `http://localhost:8080`.

## 5. API overview
- `/api/departments` — department CRUD
- `/api/users` — user CRUD, role and department filters
- `/api/assets` — asset CRUD, department/type/status filters
- `/api/requests` — request CRUD, filters, technician assignment and status transitions
- `/api/maintenance-updates` — repair updates and history

Use the included Postman collection to test endpoints. Create a department first, then create users, assets, and service requests.

## 6. Sample JSON
Department:
```json
{"departmentName":"Computer Science","building":"Block A","floor":2}
```
User (department relationship uses nested ID):
```json
{"name":"Rahul Sharma","email":"rahul@gmail.com","password":"change-this","phone":"9876543210","role":"FACULTY","department":{"departmentId":1}}
```
Technician:
```json
{"name":"Technician One","email":"tech@gmail.com","password":"change-this","phone":"9876543211","role":"TECHNICIAN","department":{"departmentId":1}}
```
Asset:
```json
{"assetName":"Dell Desktop","assetCode":"CS-DESK-101","assetType":"COMPUTER","department":{"departmentId":1},"location":"Lab 1","purchaseDate":"2025-06-15","assetStatus":"ACTIVE"}
```
Request:
```json
{"title":"Computer Not Starting","description":"Desktop is not booting.","priority":"HIGH","user":{"userId":1},"asset":{"assetId":1}}
```
Maintenance update:
```json
{"request":{"requestId":1},"technician":{"userId":2},"updateDescription":"Checked power supply.","updatedStatus":"IN_PROGRESS"}
```

## 7. Important notes
- This is an educational starter project, not production-ready.
- Passwords are stored as submitted in this starter. Before real deployment, add Spring Security, BCrypt password hashing, authentication, authorization and role-based access control.
- Technician identity is checked for assignment when adding maintenance updates. The status endpoint is a demo admin operation; secure it before deployment.
- The status transition endpoint allows OPEN→ASSIGNED→IN_PROGRESS→RESOLVED→CLOSED. The assignment endpoint sets ASSIGNED.
- Add DTOs, pagination, stronger validation, audit logging, tests and deployment configuration before production.
- Avoid committing real passwords or personal data to GitHub.
