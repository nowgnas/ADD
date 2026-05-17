# Dependency Rule

Dependencies should point from outer workflow code toward stable domain policy.

- Controllers call application services.
- Application services coordinate policies, repositories, and clients.
- Domain code should not depend on Spring or JPA.
- Infrastructure maps external state to domain objects.

Shared code under `common` must stay small and generic.
