#!/usr/bin/env bash

echo "--- command: write side ---"
curl --request POST http://localhost:9915/orders \
  --header 'Content-Type: application/json' \
  --data '{"customerId":"cust-7","itemDescription":"Wireless Mouse","amount":24.99}'

echo
echo "--- query: read side, already-projected, ready-to-render summary ---"
curl http://localhost:9915/orders/summary
echo
curl "http://localhost:9915/orders/summary?customerId=cust-7"
