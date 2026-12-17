# ADR 0001: Keep the domain module framework-independent

- Status: Accepted
- Decision: `order-domain` contains only Java domain objects, value objects, state, exceptions, and domain events.
- Reason: Business rules remain testable and independent of delivery, persistence, and framework choices.
- Consequence: Application ports and infrastructure adapters depend inward on the domain; the domain does not depend on them.
