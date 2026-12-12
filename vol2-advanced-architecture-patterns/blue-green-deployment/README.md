# Blue-Green Deployment

Two beans implement `VersionedService`: `BlueService` (version "1.0", the environment live
at startup) and `GreenService` (version "2.0", deployed and running from the moment the
app starts, but receiving no real traffic yet — exactly like a real Green environment
sitting idle behind the load balancer, fully warmed up and ready). `TrafficRouter` holds
the one mutable field the whole pattern depends on: which environment is "active." `GET
/service` always calls whichever one is active; `POST /admin/switch/{color}` flips that
field.

Because both environments are already running (nothing gets started, stopped, or
redeployed when you switch), cutting traffic from Blue to Green — or rolling back from
Green to Blue — is the exact same one-line operation, takes effect on the very next
request, and needs zero restart. That's the "instant rollback" property the book
describes: rollback isn't a redeploy-in-reverse, it's just calling the switch endpoint
again with the other color.

Run:

```bash
mvn spring-boot:run
```
