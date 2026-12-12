# Gateway Backend Service

Plain REST service that the `gateway` module routes to for any request matching `Path=/api/users/**`. Its response includes `servedBy` so you can confirm the request actually reached this instance through the gateway.

Run:

```bash
mvn spring-boot:run
```
