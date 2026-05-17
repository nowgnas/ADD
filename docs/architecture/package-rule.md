# Package Rule

## Feature-first Package

Feature-first packaging keeps related code together. An agent working on wishlist behavior can inspect `features/wishlist` without scanning unrelated layers.

## Source Set Separation

Production code belongs under `src/main/java`. Test code belongs under `src/test/java` with the same package path.

## Responsibilities

- `api`: HTTP requests, validation, response DTOs
- `application`: use cases, query services, transaction boundaries
- `domain`: model and business policy
- `infrastructure`: JPA entities, repositories, external clients

## Dependency Direction

```text
api -> application -> domain
application -> infrastructure abstraction
infrastructure -> domain
```

This example lets application services use the `WishlistRepository` component in the infrastructure package for simplicity. A stricter production design can split repository ports into the application or domain layer and keep JPA adapters in infrastructure.
