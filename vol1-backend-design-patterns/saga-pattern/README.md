# Saga Pattern (Orchestration)

`OrderSagaOrchestrator` runs three local steps in sequence — reserve inventory, charge payment, create
shipment — pushing each step's compensating action onto a stack as it succeeds. If a step throws (here,
`PaymentService` deliberately declines any charge over 1000), the orchestrator unwinds that stack, running
compensations in reverse: refund the payment, release the inventory. Nothing is "rolled back" — every
forward step and every compensating step is a real, separate, committed action; the response's `log`
field shows you the exact order they ran in.

Run:

```bash
mvn spring-boot:run
```
