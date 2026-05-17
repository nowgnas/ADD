# Agent Driven Development

Agent Driven Development is a repository practice that makes automated work reviewable and bounded. It gives an agent the context it needs before editing, defines a task-sized scope, and records verification results for human review.

## Difference From Common Architectures

Traditional 3 Layered Architecture focuses on presentation, service, and persistence layers. Hexagonal Architecture focuses on ports and adapters. ADD does not replace those styles. It adds operational rules for how humans and agents safely change the codebase.

## Context Boundary

Agents read `AGENTS.md`, architecture docs, feature docs, and the current task before changing files.

## Task Boundary

Each meaningful change starts from a document under `docs/tasks`. The document states goals, scope, non-goals, and verification.

## Change Boundary

Agents edit only files in scope. If more files are needed, the reason is recorded in the task document.

## Verification Boundary

Agents run the documented verification command and record the result. The default command is `./gradlew clean test`.

## Human Review Boundary

Humans review scope, tests, policy changes, and the final task summary before merging.

## Project Application

This project demonstrates ADD with a small wishlist feature, feature-first packages, task documents, ADRs, and Git Flow docs.
