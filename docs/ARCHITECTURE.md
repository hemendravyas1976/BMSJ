# BMS architecture

React UI -> CustomerController -> CustomerService -> CustomerRepository -> Hibernate/JPA -> PostgreSQL.

- controller: HTTP routes and response status codes
- dto: request/response contracts; do not expose JPA entities directly
- service: use cases, business rules and transaction boundaries
- repository: persistence abstraction; Spring Data JPA provides implementation
- entity: persisted business data model
- exception: consistent API error responses
- config: CORS and application configuration

The API controller should be thin. Put business workflows in the service and persistence queries in repositories. Flyway migrations are the schema source of truth.

Suggested future modules: Product CRUD, authentication/authorization, audit fields, integration tests with Testcontainers, CI pipeline and production logging/metrics.
