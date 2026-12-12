# Saga Pattern (Choreography)

The choreography-style contrast to the sibling orchestration module,
[`backend-design-patterns/saga-pattern`](../../../The_Backend_Engineers_Field_Guide/backend-design-patterns/saga-pattern)
(Volume 1). **Same business scenario — checkout, reserve inventory, charge payment, ship,
compensate on failure — deliberately implemented with the opposite coordination style,**
so the two modules' READMEs, code, and console logs can be read side by side.

## Orchestration vs. Choreography, concretely

| | `saga-pattern` (orchestration) | `saga-choreography` (this module) |
| --- | --- | --- |
| Coordinator | One `OrderSagaOrchestrator` explicitly calls `reserve()`, `charge()`, `createShipment()` in order | **None.** `OrderService`, `InventoryService`, `PaymentService`, `ShippingService` are four independent `@Component`s that only publish and `@EventListener`-react to events |
| How a step is triggered | A direct method call from the orchestrator | An `ApplicationEventPublisher.publishEvent(...)` call nobody downstream is aware of |
| Compensation | The orchestrator pops a `Deque<Runnable>` of compensating actions it pushed itself | `PaymentFailedEvent` → `InventoryService` reacts on its own → publishes `InventoryReleasedEvent` → `OrderService` reacts on its own — no object drives this sequence |
| "What happened?" | One `SagaResult.log` field, returned directly by `POST /checkout` | No such object exists. `GET /orders/{id}` reads a `Map<orderId, List<String>>` that every listener independently appended to |
| Visible state | `SagaResult.finalState` — always current, always in one place | Only knowable by asking each order for its status separately, same as this module's `GET /orders/{id}` |

Both modules use the *identical* business rule to trigger the failure path — `PaymentService`
declines any charge over `1000` — so posting `amount: 5000` to either module's checkout
endpoint exercises the same "which coordination style handles this failure more legibly"
comparison.

## Choreography's Hidden Complexity

Straight from the book (Chapter 3, §6):

> Pose this scenario to yourself honestly: your saga has 30 steps, and step 9 fails. To debug
> it, you now need to answer, by reconstructing state from event logs scattered across a dozen
> services: Which event fired? Who consumed it? Which topic was it on? Which step actually
> failed? Which compensation event started as a result? Did *that* compensation itself fail
> somewhere downstream? What is the current overall state of this saga, right now, for a
> customer on the phone with support? [...] Workflow logic becomes implicit and distributed
> across every service. Hard to debug at scale.

This module only has 4 steps, so choreography is still genuinely pleasant here — that's
deliberate, it's the case choreography is *good* at. But even at 4 steps you can already feel
the shape of the problem: nothing in this codebase says, in one place, "checkout ⇒ reserve ⇒
charge ⇒ ship." That sequence only exists as an emergent property of which `@EventListener`
happens to be listening for which event — you have to read all four service classes and
mentally wire the graph together yourself. The `OrderTimeline` bean in this module exists
*only* for testability; a real choreography system has no such bean, and reconstructing "what
happened to order #128" means grepping four services' logs, exactly as the book describes.

## The event chain

Forward (happy path):

```
POST /checkout
  -> OrderService publishes OrderPlacedEvent
    -> InventoryService reacts, publishes InventoryReservedEvent
      -> PaymentService reacts, publishes PaymentChargedEvent   (amount <= 1000)
        -> ShippingService reacts, publishes ShipmentCreatedEvent
          -> OrderService reacts, marks the order COMPLETED
```

Compensation (failure path):

```
        -> PaymentService reacts, publishes PaymentFailedEvent  (amount > 1000)
          -> InventoryService reacts, publishes InventoryReleasedEvent
            -> OrderService reacts, marks the order CANCELLED
```

Every arrow above is a separate, independent `@EventListener` — no method call crosses a
service boundary anywhere in this module. All four services communicate exclusively through
Spring's `ApplicationEventPublisher`/`@EventListener`, which is what keeps this module
runnable with zero external infrastructure (no Kafka broker) while still being genuinely
decentralized, event-driven choreography rather than orchestration in disguise. Spring
dispatches `@EventListener`s synchronously by default, so by the time `POST /checkout`
returns, the whole chain above has already run — but the response deliberately doesn't
reveal that, returning only `{"orderId": "..."}"`, because in a real choreography (separate
services, a real broker) the caller genuinely couldn't know the outcome synchronously either.

### What was actually observed running this module

- `POST /checkout {"amount":250.00}` → `GET /orders/{id}` → `status: COMPLETED`, timeline:
  `Placed → Reserved → Charged → Shipped → Completed`.
- `POST /checkout {"amount":5000.00}` → `GET /orders/{id}` → `status: CANCELLED`, timeline:
  `Placed → Reserved → PaymentFailed → Released → Cancelled`.
- The console log for both requests shows every `[choreography]`-prefixed publish/receive
  pair in order, with no line anywhere naming a coordinator — e.g. for the failure case:
  `PaymentService: DECLINED charge ... publishing PaymentFailedEvent` immediately followed
  by `InventoryService: received PaymentFailedEvent ... publishing InventoryReleasedEvent`
  immediately followed by `OrderService: received InventoryReleasedEvent ... marked CANCELLED`
  — three separate classes, each reacting only to the event it cares about.

## Endpoints

| Method & Path | Purpose |
| --- | --- |
| `POST /checkout` | Body `{"amount":...}`. Publishes `OrderPlacedEvent` and returns `{"orderId":...}` |
| `GET /orders/{id}` | Final status + the full reaction timeline for that order |

## Run

```bash
mvn spring-boot:run
```

Then, in another terminal:

```bash
./curl.sh
```
