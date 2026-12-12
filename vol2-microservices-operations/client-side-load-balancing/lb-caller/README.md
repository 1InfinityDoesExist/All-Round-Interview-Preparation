# Client-Side Load Balancing (lb-caller)

A `@LoadBalanced RestTemplate` calls the logical service name `backend-service`, which `StaticBackendListConfiguration` resolves to two hardcoded instances (`localhost:9967`, `localhost:9968`) via a static `ServiceInstanceListSupplier` -- no Eureka needed. Spring Cloud LoadBalancer's default `RoundRobinLoadBalancer` then round-robins across them on every call.

Run (after starting `backend-a` on 9967 and `backend-b` on 9968):

```bash
mvn spring-boot:run
```
