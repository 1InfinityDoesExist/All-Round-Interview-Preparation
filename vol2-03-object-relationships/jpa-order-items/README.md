# JPA Order Items

This application maps a bidirectional one-to-many relationship. `LineItem.order` owns the foreign key, `CustomerOrder.items` uses `mappedBy`, and the parent's helper synchronizes both ends. Cascade persists children; orphan removal deletes a removed item.

Run:

```bash
mvn spring-boot:run
```
