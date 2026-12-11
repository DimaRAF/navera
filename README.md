# Navera Backend

REST API for **Navera**, a career-guidance platform: a user takes a short quiz, gets the four best-matching career paths with match percentages, then follows a structured learning roadmap and tracks progress topic by topic.

![Java](https://img.shields.io/badge/Java-17-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5-6DB33F) ![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-336791) ![Build](https://github.com/dimaraf/navera-backend/actions/workflows/build.yml/badge.svg)

---

## Overview

Choosing a career path in tech is hard when every path looks equally attractive. Navera turns that choice into data:

1. The user signs up, verifies their email and logs in.
2. The user answers an assessment. Each answer carries weights toward different career paths.
3. The backend ranks the paths and returns the top four with a match percentage.
4. For each path the user gets skills, career opportunities, a roadmap (sections, then topics, then learning resources) and a progress tracker.

This repository contains the backend only. The Next.js frontend is not part of this repository.

---

## Features

- **Authentication and accounts:** signup, login, email verification (24 h token), password reset (1 h token).
- **Weighted assessment engine:** each answer choice maps to career paths with a score; scores are summed per path and the top four are ranked.
- **Career catalog:** career paths with skills, opportunities, market data and difficulty.
- **Learning roadmaps:** sections and topics with resources, plus per-user completion tracking at topic, section and path level.
- **Role-based access:** `USER` and `ADMIN`, with ownership checks on user data.
- **API documentation:** interactive Swagger UI generated from the code.

---

## How the recommendation works

```
for each answer (question, choice):
    for each (choice -> career path, score) row:
        total[path] += score

top4  = the 4 paths with the highest total
match = total[path] * 100 / total[best path]      # best path = 100%
```

The result of every attempt is stored (`QuizAttempts`, `UserAnswers`, `UserQuizResults` with `score`, `matchPercentage`, `rankOrder`), so the latest recommendation can be read back at any time through `GET /quiz-results/recommended-career-paths`.

---

## Architecture

A classic layered Spring Boot application:

```
controllers   ->  services (interface + implementation)  ->  repositories  ->  PostgreSQL
     |                         |
     |                         +-- business rules: scoring, progress, account flows
     +-- DTO records (otds) with Bean Validation
config        JWT filter, JWT helper, Spring Security configuration
shared        global exception handling and the response envelope
utils         ownership checks used by @PreAuthorize
```

```
src/main/java/com/navera/navera_backend
├── abstracts/     service interfaces
├── config/        SecurityConfig, JwtAuthFilter, JwtHelper
├── controllers/   8 REST controllers
├── entities/      15 JPA entities
├── otds/          request/response records
├── reposotry/     Spring Data JPA repositories
├── services/      service implementations, EmailService
├── shared/        CustomResonseException, GlobalExceptionResponse, GlobaleResponse
└── utils/         SecurityUtils
```

### Data model (15 entities)

| Area | Entities |
|---|---|
| Accounts | `Users`, `PasswordRestToken` |
| Assessment | `Questions`, `Choices`, `ChoiceCareerScores`, `QuizAttempts`, `UserAnswers`, `UserQuizResults` |
| Careers | `CareerPaths`, `Skills`, `CareerOpportunities` |
| Learning | `RoadmapSections`, `RoadmapTopics`, `Resources`, `UserProgress` |

---

## Security

- Stateless authentication with **JWT** (HMAC-SHA signed, 14-day expiry), validated by a custom `OncePerRequestFilter`.
- Passwords hashed with **BCrypt**.
- Role-based rules in `SecurityConfig` (`GET /users` is admin-only) plus method-level `@PreAuthorize("@securityUtils.isOwner(#userId)")` so users can only read, update or delete their own account.
- Email verification and password-reset tokens are random UUIDs with expiry.
- Input validation with Bean Validation on every request record.
- No secrets in the repository: configuration is read from environment variables (see `.env.example`).

---

## API

Base URL: `http://localhost:8081`. Interactive docs: `http://localhost:8081/swagger-ui.html`.
Every endpoint requires `Authorization: Bearer <token>` unless it is marked **public**.

| Method | Path | Access | Description |
|---|---|---|---|
| POST | `/auth/signup` | public | Create an account and send a verification email |
| POST | `/auth/login` | public | Returns a JWT |
| POST | `/auth/verify-email?token=` | public | Verify the email address |
| POST | `/auth/forgot-password/{username}` | public | Send a reset email |
| POST | `/auth/reset-password` | public | Set a new password with the reset token |
| GET | `/users` | admin | List users |
| GET / PUT / DELETE | `/users/{userId}` | owner | Read, update or delete your own account |
| GET | `/questions`, `/questions/{id}` | user | Assessment questions |
| GET | `/choices/{questionId}` | user | Choices of a question |
| POST | `/questions/submit` | user | Submit answers and get the ranked career paths |
| GET | `/quiz-results/recommended-career-paths` | user | Latest recommendation |
| GET | `/career_paths`, `/career_paths/{id}` | user | Career catalog |
| GET | `/career_paths/{id}/skills` | user | Skills of a path |
| GET | `/career_paths/{id}/career-opportunities` | user | Opportunities of a path |
| GET | `/career_paths/{id}/roadmap-sections` | user | Roadmap sections of a path |
| GET | `/career_paths/{id}/progress` | user | Your progress on a path |
| GET | `/roadmap-sections/{id}/roadmap-topics` | user | Topics of a section |
| GET | `/roadmap-sections/{id}/progress` | user | Your progress on a section |
| GET | `/roadmap-topics/{id}/resources` | user | Learning resources of a topic |
| PATCH | `/roadmap-topics/{id}/toggle` | user | Mark a topic completed or not completed |

### Example

```bash
# 1. Sign up, then verify the email with the token you receive
curl -X POST localhost:8081/auth/signup -H 'Content-Type: application/json' \
  -d '{"username":"dima","password":"secret123","firstName":"Dima","lastName":"R","email":"dima@example.com"}'

# 2. Log in
curl -X POST localhost:8081/auth/login -H 'Content-Type: application/json' \
  -d '{"username":"dima","password":"secret123"}'

# 3. Submit the assessment
curl -X POST localhost:8081/questions/submit \
  -H "Authorization: Bearer $TOKEN" -H 'Content-Type: application/json' \
  -d '{"answers":[{"questionId":1,"choiceId":3},{"questionId":2,"choiceId":7}]}'
```

---

## Tech stack

| Layer | Technology |
|---|---|
| Language / framework | Java 17, Spring Boot 3.5, Spring Web |
| Security | Spring Security, JJWT 0.12 |
| Persistence | Spring Data JPA (Hibernate), PostgreSQL |
| Validation | Jakarta Bean Validation |
| Email | Spring Mail (SMTP) |
| Docs | springdoc-openapi (Swagger UI) |
| Build | Maven (wrapper included) |
| CI | GitHub Actions (compile and package) |

---

## Getting started

### Prerequisites

- Java 17
- Docker (for PostgreSQL) or a local PostgreSQL 14+
- An SMTP account if you want the verification and reset emails to be delivered (for Gmail, use an app password)

### Run

```bash
# 1. Database
docker compose up -d

# 2. Configuration
cp .env.example .env
#    edit .env: set JWT_SECRET (openssl rand -base64 48) and the mail settings
set -a && source .env && set +a

# 3. Start the API (DDL_AUTO=update creates the tables on the first run)
./mvnw spring-boot:run
```

Open `http://localhost:8081/swagger-ui.html`.

### Configuration

| Variable | Required | Default | Purpose |
|---|---|---|---|
| `JWT_SECRET` | yes | none | Base64-encoded signing key (`openssl rand -base64 48`) |
| `DB_URL` | no | `jdbc:postgresql://localhost:5432/navera` | Database URL |
| `DB_USERNAME` / `DB_PASSWORD` | no | `navera` / `navera` | Database credentials |
| `DDL_AUTO` | no | `validate` | Use `update` on the first run |
| `MAIL_USERNAME` / `MAIL_PASSWORD` | for email | none | SMTP credentials |
| `MAIL_HOST` / `MAIL_PORT` | no | `smtp.gmail.com` / `587` | SMTP server |
| `BACKEND_ORIGIN` | no | `http://localhost:3000` | Base URL used in email links |
| `SERVER_PORT` | no | `8081` | HTTP port |

The assessment needs questions, choices, career paths and score weights in the database. This repository does not ship seed data, so load your own content before calling `/questions`.

---

## Project status and roadmap

This is a working backend that I built as a learning project and I am still improving it. Known limitations, in the order I plan to address them:

- [ ] **Tests:** only a context-load test exists. Add service unit tests (scoring, progress) and integration tests with Testcontainers.
- [ ] **Schema migrations:** replace Hibernate DDL with Flyway migrations.
- [ ] **Caching:** cache the read-heavy career catalog and roadmaps with Redis.
- [ ] **Authorization:** restrict create, update and delete on the career catalog to `ADMIN` (currently any authenticated user can call them).
- [ ] **Web security:** configure CORS for the frontend origin and enable CSRF protection where cookies are used.
- [ ] **Seed data and a Dockerfile** for one-command startup.

---

## Author

**Dima Rafaat**, Software Engineer. [GitHub](https://github.com/dimaraf) | [LinkedIn](https://www.linkedin.com/in/dimarafat)
