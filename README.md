# MarketOps — Supermarket Sales & Inventory

A supermarket operations API rebuilt to professional standard: products, branches, per-branch inventory and atomic sales that decrement stock without ever going negative.

## Roadmap

- [x] Phase 0 — Professional foundations, PostgreSQL, CI
- [x] Phase 1 — Products, branches, inventory, Flyway schema
- [x] Phase 2 — Atomic sales, stock decrement, statistics
- [x] Phase 3 — JWT roles, demo seed, dashboard
- [x] Phase 4 — Deployment and live demo

## Run locally

```bash
docker compose up -d
./mvnw spring-boot:run
```

Java 21, Spring Boot, PostgreSQL, Flyway.

## Live demo

https://market.davidepinna.dev — two Zürich branches, demo sales and low-stock detection. Sell from the dashboard and watch revenue and stock move. The free-tier backend may take about a minute to wake.

Demo login: `admin@marketops.example` / `demo1234` (synthetic data only).
