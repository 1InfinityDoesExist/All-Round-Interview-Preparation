#!/usr/bin/env bash

echo "--- first attempt: freshly charged, replayed=false ---"
curl --request POST http://localhost:9914/payments \
  --header 'Content-Type: application/json' \
  --header 'Idempotency-Key: order-128-charge' \
  --data '{"customerId":"cust-1","amount":50000}'

echo
echo "--- simulate the client retrying after a timeout: SAME key, SAME body ---"
echo "--- server returns the ORIGINAL payment, replayed=true — no double charge ---"
curl --request POST http://localhost:9914/payments \
  --header 'Content-Type: application/json' \
  --header 'Idempotency-Key: order-128-charge' \
  --data '{"customerId":"cust-1","amount":50000}'
