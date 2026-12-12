#!/usr/bin/env bash

echo "--- happy path: every step succeeds ---"
curl --request POST http://localhost:9912/checkout \
  --header 'Content-Type: application/json' \
  --data '{"customerId":"cust-1","amount":250.00}'

echo
echo "--- amount over 1000: payment declines, watch it compensate ---"
curl --request POST http://localhost:9912/checkout \
  --header 'Content-Type: application/json' \
  --data '{"customerId":"cust-2","amount":5000.00}'
