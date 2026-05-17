# Task 0001 - Implement Wishlist Basic Flow

## Goal

Implement the basic wishlist API and documentation for the ADD Spring example.

## Background

This task creates a runnable Spring Boot project that demonstrates feature-first package architecture and agent-readable task boundaries.

## Scope

- `AGENTS.md`
- `README.md`
- `build.gradle`
- `settings.gradle`
- `gradle.properties`
- `.gitignore`
- `.github/**`
- `docs/**`
- `src/main/java/com/example/add/**`
- `src/main/resources/**`
- `src/test/java/com/example/add/**`
- `src/test/resources/**`

## Non-goals

- Real product service integration
- Authentication or authorization
- Production database configuration

## Constraints

- Keep tests under `src/test/java`.
- Keep production code under `src/main/java`.
- Use soft delete for wishlist removal.

## Agent Instructions

Read the ADD docs and wishlist feature docs before modifying this task.

## Implementation Plan

1. Create Gradle Spring Boot project files.
2. Add ADD and Git Flow documentation.
3. Implement wishlist domain, persistence, use cases, and API.
4. Add domain, application, and controller tests.
5. Run `./gradlew clean test`.
6. Record results and review notes.

## Test Plan

- `./gradlew clean test`
- `./gradlew bootRun` for runtime startup when local Java 25 is available.

## Progress

- [x] Requirement clarified
- [x] Design reviewed
- [x] Implemented
- [x] Tested
- [x] Documented
- [ ] Human reviewed

## Change Log

- Created the initial ADD Spring wishlist example project.
- Selected Spring Boot 4.0.6 after checking the current Spring Boot Gradle plugin documentation and plugin portal.

## Test Result

- `./gradlew clean test`: passed. 14 tests completed successfully.
- `./gradlew bootRun`: application started successfully with Java 25.0.3 and Tomcat on port 8080. The smoke test process was then stopped manually, so Gradle reported exit value 143 after graceful shutdown.

## Review Notes

- `ProductClient` is a stub by design: `INVALID` means missing, all other product numbers exist.
- The repository is implemented as an infrastructure component used by application services for simplicity. `docs/architecture/package-rule.md` records the stricter port/adapter improvement path.
- Gradle Foojay toolchain resolver is configured so local environments without JDK 25 can auto-provision a Java 25 toolchain.

## Final Summary

- Created a Spring Boot 4.0.6 wishlist example using Java 25 toolchain and Gradle 9 wrapper.
- Added ADD architecture docs, ADRs, Git Flow docs, task docs, and PR/CI templates.
- Implemented wishlist add, remove, and list APIs with feature-first packages, H2/JPA persistence, soft delete, and product existence stub policy.
- Added domain, application, and MockMvc controller tests.
- Verified `./gradlew clean test` passes and confirmed `./gradlew bootRun` starts the application.
