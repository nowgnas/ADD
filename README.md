# ADD Spring Wishlist Example

This project is a Spring Boot example for experimenting with Agent Driven Development package architecture and Git Flow.

## Tech Stack

- Java 25 toolchain
- Spring Boot 4.0.6
- Gradle 9.x wrapper
- Spring Web MVC, Spring Data JPA, Validation
- H2 in-memory database
- JUnit 5 and Spring Boot Test

## Why Agent Driven Development?

The repository keeps architecture rules, task boundaries, and review notes close to the code. An agent can read a small set of documents, understand its allowed change scope, implement a feature, and record verification results for a human reviewer.

## Package Architecture

Feature code lives under `com.example.add.features.wishlist`.

```text
api -> application -> domain
application -> infrastructure abstraction
infrastructure -> domain
```

Tests mirror the production package under `src/test/java`.

## Git Flow

Branch names follow `main`, `develop`, `task/*`, `agent/*`, `review/*`, and `hotfix/*`. See `docs/git-flow/branch-strategy.md`.

## How to Run

```bash
./gradlew bootRun
```

## How to Test

```bash
./gradlew clean test
```

## Agent Work Rule

Before changing code, read `AGENTS.md`, the ADD architecture document, the feature README, and the current task document.

## Example API

```http
POST /api/wishlists
Content-Type: application/json

{"memberNo":1001,"productNo":"P0001"}
```

```http
GET /api/wishlists?memberNo=1001
DELETE /api/wishlists?memberNo=1001&productNo=P0001
```
