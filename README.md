# Order Management – Task 2

Java 17 multi-module Maven project demonstrating a pure order domain model, application ports, adapters, architecture decisions, and JUnit tests.

## Modules
- `order-domain` – Order aggregate, states, immutable order lines, domain events and business exceptions. No Spring/JPA/database dependencies.
- `order-application` – Commands, use-case service, and persistence/notification/time ports.
- `order-adapter` – In-memory repository and notification adapters, plus system time provider.
- `order-test` – Automated domain and application tests.

## Requirements
Java 17 and Maven 3.8+ are required.

## Build and test
From the root folder run:

```bash
mvn clean verify
```

## Business rules implemented
- Only non-empty draft orders can be confirmed.
- Order-line quantity must be positive; line prices are immutable `BigDecimal` values.
- Only confirmed orders can be paid, and payment must equal the order total.
- Cancelled orders cannot be paid; paid or cancelled orders cannot be cancelled again.
- Order totals are calculated from immutable line prices and quantities.
- Confirmation, payment, and cancellation raise domain events.

See `docs/adr/` for architecture decision records.
