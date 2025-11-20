# Warehouse Management API

Spring Boot 3.x RESTful API for managing a shop warehouse, including items, variants, pricing, and stock tracking. Data is stored in H2 database.

## Requirements satisfied
- Java 17 / Spring Boot 3.2
- File H2 persistence
- CRUD endpoints for items and variants
- Stock management endpoints that prevent overselling
- REST design with validation and error handling

## Running the application

```bash
mvn spring-boot:run
```
The API starts at `http://localhost:8080`.

## Database Access
Access the H2 console at `http://localhost:8080/h2-console`<br/>
`URL= jdbc:h2:./target/warehouseman`<br/>
`User= root`<br/>
`Password= pass123`

## Design decisions
- **Item/Variant separation:** Items describe a product family while variants capture purchasable options with their own price and stock.
- **Dedicated inventory endpoints:** Restock and sell operations live under `/api/stock` to highlight that stock adjustments are transactional and validated. Selling calls enforce that quantity does not exceed available stock.
- **Mapping:** Controllers never expose entities directly. DTOs with validation annotations keep the HTTP contract stable and self-documenting.

## Assumptions
- Selling is variant-based—customers purchase a concrete variant, not a generic item.
- Prices are stored as `BigDecimal` and assumed to be in a single currency.
- Inventory adjustments happen atomically and sequentially via the API; no additional locking is required beyond Spring/JPA defaults for this exercise.

## Postman Collection with Example
[Warehouseman.postman_collection.json](doc/Warehouseman.postman_collection.json)