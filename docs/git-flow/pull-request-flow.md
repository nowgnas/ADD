# Pull Request Flow

1. Create a task document under `docs/tasks`.
2. Create a task branch.
3. Create an agent branch when agent implementation is needed.
4. The agent implements within scope.
5. The agent runs tests and records the result in the task document.
6. A human reviews change scope, tests, and policy docs.
7. Merge to `develop` after review.
8. Merge to `main` for release.

## PR Checklist

- [ ] Task document exists.
- [ ] There are no out-of-scope changes.
- [ ] Feature README is current.
- [ ] Tests were added or updated.
- [ ] `./gradlew clean test` passes.
- [ ] Agent work summary is recorded.
- [ ] Risky changes for human review are marked.
