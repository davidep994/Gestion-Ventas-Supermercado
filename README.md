# MarketOps — Supermarket Sales & Inventory

A supermarket operations API rebuilt to professional standard: products, branches, per-branch inventory and atomic sales that decrement stock without ever going negative.

## Roadmap

- [x] Phase 0 — Professional foundations, PostgreSQL, CI
- [ ] Phase 1 — Products, branches, inventory, Flyway schema
- [ ] Phase 2 — Atomic sales, stock decrement, statistics
- [ ] Phase 3 — JWT roles, demo seed, dashboard
- [ ] Phase 4 — Deployment and live demo

## Run locally

```bash
docker compose up -d
./mvnw spring-boot:run
```

Java 21, Spring Boot, PostgreSQL, Flyway.
