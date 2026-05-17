# ADR 0002 - Separate Main and Test Source Set

## Status

Accepted

## Decision

Production code stays under `src/main/java`; tests stay under `src/test/java`.

## Consequences

The build keeps runtime artifacts free of test code, while tests can mirror production packages.
