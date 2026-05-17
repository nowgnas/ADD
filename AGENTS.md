# Agent Work Guide

This repository is an Agent Driven Development example for a Spring Boot wishlist service.

## Read Before Work

1. `AGENTS.md`
2. `docs/architecture/agent-driven-development.md`
3. `docs/features/wishlist/README.md`
4. The current task document under `docs/tasks/`

## Change Boundary

Read the task document before editing. Only change files listed in its `Scope`.
When a scope change is required, record the reason in the task document `Change Log` or `Review Notes` before continuing.

## Work Summary

Every agent change must end with a short summary in the task document:

- changed files or areas
- test command and result
- risks or human review points

## Test Rule

Run `./gradlew clean test` after implementation. For runtime checks, use `./gradlew bootRun`.
If a command cannot run because of local tooling, record the exact blocker in the task document.

## Do Not

- Do not create test code under `src/main/java`.
- Do not perform large refactors without a task document.
- Do not change files outside task scope without recording why.
- Do not delete failing tests to make the build pass.
- Do not leave README or feature docs inconsistent with code.
