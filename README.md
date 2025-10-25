# Spring AOP (Aspect-Oriented Programming) – Logging & Auditing

This demo shows how to use **Spring AOP** to implement cross-cutting concerns:
- Logging method entry/exit and execution time
- Auditing important business actions (persisted to DB)
- Custom `@Audit` annotation to mark methods for auditing

## Features
- `LoggingAspect` logs method arguments, return values and duration.
- `AuditAspect` writes an `AuditLog` record for methods annotated with `@Audit`.
- H2 in-memory DB for audit persistence.
- Example endpoints:
  - `GET /api/greet?name=Vish` — simple method logging
  - `POST /api/orders` — annotated with `@Audit`, creates an audit entry
  - `GET /api/audits` — list stored audit records

## Run
```bash
mvn clean package
mvn spring-boot:run
