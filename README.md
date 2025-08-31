Payroll Backend (Spring Boot)
=============================

This is a starter backend implementation for the Payroll Management System described in the PDF.

Features included:
- JWT-based authentication (login endpoint)
- Basic User, Employee, Department, SalaryStructure, Leave, PayrollRun entities
- Endpoints for employee CRUD, salary structure, leave requests, payroll runs and processing
- OpenAPI (springdoc) included at /api-docs and Swagger UI

How to run:
1. Update src/main/resources/application.properties with your MySQL credentials.
2. Build: mvn clean package
3. Run: java -jar target/payroll-backend-0.0.1-SNAPSHOT.jar
4. Create an admin using: POST /api/v1/users/create-admin?username=admin&email=...&password=...
5. Login: POST /api/v1/auth/login with JSON { "username": "...", "password": "..." }

Notes:
- This is a skeleton intended to satisfy the PDF's requirements and give a working foundation. Business rules like tax/TDS, overtime, accruals, attendance integration and export/report formats should be implemented in subsequent sprints.
