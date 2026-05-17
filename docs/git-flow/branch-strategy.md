# Branch Strategy

```text
main
develop
task/{task-id}-{short-description}
agent/{task-id}-{short-description}
review/{task-id}-{short-description}
hotfix/{issue-id}-{short-description}
```

- `main`: deployable stable branch
- `develop`: integration branch for the next release
- `task/*`: human-defined task branch
- `agent/*`: branch where an agent performs implementation
- `review/*`: branch for follow-up changes after human review
- `hotfix/*`: emergency fix branch
