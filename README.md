# BMS — Java + React starter

Training project: Java 21, Spring Boot 3.5, Spring Data JPA/Hibernate, PostgreSQL, Flyway, React, TypeScript, Vite and Material UI.

## Run locally
1. Install JDK 21, Maven 3.9+, Node.js 20+ and Docker.
2. From this folder run `docker compose up -d postgres`.
3. Run backend: `cd backend && mvn spring-boot:run`.
4. Run frontend in another terminal: `cd frontend && npm install && npm run dev`.
5. Open Swagger at http://localhost:8080/swagger-ui.html and React at http://localhost:5173.

PostgreSQL local training connection: localhost:5432 / bmsdb / bms_user / bms_local_password.
These credentials are for local learning only. Change them outside a local machine.

The starter is a learning scaffold, not production-ready. Add authentication/authorization, stronger tests, monitoring and production secrets management before deployment. Hibernate is used through Spring Data JPA. Flyway manages schema changes; Hibernate ddl-auto is set to validate.
