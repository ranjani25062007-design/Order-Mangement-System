# ADR 0002: Use ports and adapters

- Status: Accepted
- Decision: The application layer defines repository, notification, and time ports. The adapter module provides in-memory implementations.
- Reason: Application use cases can be tested without a database, messaging provider, or system clock.
- Consequence: Infrastructure implementations can be replaced without changing business rules.
