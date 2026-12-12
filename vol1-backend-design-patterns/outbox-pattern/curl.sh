#!/usr/bin/env bash

curl --request POST http://localhost:9911/orders \
  --header 'Content-Type: application/json' \
  --data '{"customerId":"cust-42","amount":149.99}'

# Watch the application log: within ~2 seconds you should see
#   [broker] published OrderPlaced -> {"orderId":1,...}
# printed by the scheduled OutboxRelay, proving the event was written
# durably first and published afterward, not in the same step.
