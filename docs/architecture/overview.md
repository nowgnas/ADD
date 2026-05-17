# Architecture Overview

The application is a minimal wishlist backend. It is organized by feature first, then by responsibility.

`features/wishlist` contains HTTP API, use cases, domain policy, persistence mapping, and the stub product client. Shared code is limited to `common/error` and `common/time`.
