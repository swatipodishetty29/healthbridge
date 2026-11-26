
# HealthBridge – Healthcare Benefits Management API

HealthBridge is a RESTful backend application built using Java and Spring Boot to manage healthcare member benefits, eligibility verification, deductible tracking, and health plan information.

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Postman

## Features

- **Member Benefits:** Retrieve benefits associated with a healthcare member.
- **Eligibility Verification:** Check whether a member is eligible for coverage on a given date.
- **Deductible Tracking:** Retrieve total deductible, amount used, and remaining balance.
- **Plan Benefits:** Retrieve benefits associated with a specific health plan.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/members/{memberNumber}/benefits` | Get member benefits |
| GET | `/api/v1/members/{memberNumber}/eligibility?date=2026-11-26` | Check eligibility |
| GET | `/api/v1/members/{memberNumber}/deductible` | Get deductible details |
| GET | `/api/v1/plans/{planId}/benefits` | Get plan benefits |

## Database

PostgreSQL is used for persistent data storage.

Main entities:
- Members
- Plans
- Benefits
- Deductibles
- Member Coverages

## Running Locally

1. Clone the repository.
2. Configure PostgreSQL and create a database named `healthbridge`.
3. Set the following environment variables:

   - `DB_URL`
   - `DB_USERNAME`
   - `DB_PASSWORD`

4. Run the application:

   `mvn spring-boot:run`

5. Access the APIs at `http://localhost:8080`.

## API Testing

All four GET endpoints have been tested successfully using Postman and returned HTTP 200 OK responses.

## Author

Developed as a backend development project using Java and Spring Boot.
