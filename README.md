# springboot-customer

[![Java CI with Maven](https://github.com/hendisantika/springboot-customer/actions/workflows/maven.yml/badge.svg)](https://github.com/hendisantika/springboot-customer/actions/workflows/maven.yml)
![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-6DB33F?logo=springboot)
![Maven](https://img.shields.io/badge/Maven-3.9.16-C71A36?logo=apachemaven)

Customer management REST API built with Spring Boot, secured with JWT, documented with OpenAPI (Swagger UI) and able to
generate reports with JasperReports.

## Tech Stack

| Component        | Version / Library                                  |
|------------------|----------------------------------------------------|
| Java             | 25 (Temurin / Corretto)                            |
| Spring Boot      | 4.2.0 (Web MVC, Data JPA, Security)                |
| Security         | Spring Security 7 + JWT (JJWT 0.13.0, HS512), BCrypt |
| API docs         | springdoc-openapi 3.2.1 (Swagger UI)               |
| Database         | MySQL 8 (runtime), H2 in-memory (tests)            |
| Reporting        | JasperReports 7.1.1                                |
| Build            | Maven 3.9.16 via Maven Wrapper                     |
| Quality          | JaCoCo, SonarQube scanner                          |

## Prerequisites

- JDK 25
- MySQL 8 running on `localhost:3306` (user `root` / password `root` by default — see
  `src/main/resources/application.properties`). The `customer` database is created automatically.

## Run

```shell
git clone https://github.com/hendisantika/springboot-customer.git
cd springboot-customer
./mvnw spring-boot:run
```

The JWT signing secret must be at least 64 bytes (HS512). Override the default for anything other than local
development:

```shell
export JWT_SECRET='a-very-long-random-secret-of-at-least-64-characters...................'
./mvnw spring-boot:run
```

## Build & Test

```shell
./mvnw clean verify
```

Tests use an H2 in-memory database (`src/test/resources/application.properties`), so no MySQL is required.

## API

| Method | Endpoint                    | Auth | Description                    |
|--------|-----------------------------|------|--------------------------------|
| POST   | `/register`                 | ❌    | Register a user                |
| POST   | `/authenticate`             | ❌    | Get a JWT token                |
| GET    | `/api/customers/getUsers`   | ✅    | List customers                 |
| POST   | `/api/customers/insert`     | ✅    | Create a customer              |
| PUT    | `/api/customers/updateUser` | ✅    | Update a customer              |
| DELETE | `/api/customers/{id}`       | ✅    | Delete a customer              |

Users are loaded from the `users` table. On startup `DemoUserInitializer` seeds two demo users if they don't exist:
`hendisantika` / `admin` (role `Admin`) and `pk` / `pk` (role `User`).

Users created via `/register` can log in right away. Passwords are stored as BCrypt hashes, usernames must be unique
(case-insensitive), and self-registered users always get role `User`.

```shell
curl -s -X POST http://localhost:8080/register \
  -H 'Content-Type: application/json' \
  -d '{"firstname":"John","lastname":"Doe","username":"john","password":"secret"}'
```

```shell
# 1. Get a token
curl -s -X POST http://localhost:8080/authenticate \
  -H 'Content-Type: application/json' \
  -d '{"username":"hendisantika","password":"admin"}'

# 2. Call a secured endpoint
curl -s http://localhost:8080/api/customers/getUsers \
  -H "Authorization: Bearer <token>"
```

### Swagger UI

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

Click **Authorize** and paste the JWT token to try secured endpoints.

## CI/CD & Dependency Updates

- **GitHub Actions** (`.github/workflows/maven.yml`): builds and tests on JDK 25 for every push and pull request to
  `master`, then submits the Maven dependency graph on push.
- **Dependabot** (`.github/dependabot.yml`): daily updates for Maven and GitHub Actions, grouped (Spring Boot,
  springdoc, JJWT, Maven plugins, minor/patch, GitHub Actions) with labels and conventional commit prefixes.

## Author

Hendi Santika — [s.id/hendisantika](https://s.id/hendisantika) · Telegram [@hendisantika34](https://t.me/hendisantika34)
