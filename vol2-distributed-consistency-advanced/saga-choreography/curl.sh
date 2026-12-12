#!/usr/bin/env bash

echo "--- happy path: amount 250, every listener in the chain succeeds ---"
RESPONSE=$(curl -s --request POST http://localhost:9992/checkout \
  --header 'Content-Type: application/json' \
  --data '{"amount":250.00}')
echo "$RESPONSE"
ORDER_1=$(echo "$RESPONSE" | grep -o '"orderId":"[^"]*"' | cut -d'"' -f4)

echo
echo "--- GET /orders/$ORDER_1 (expect COMPLETED, timeline Reserved->Charged->Shipped) ---"
curl -s http://localhost:9992/orders/$ORDER_1 ; echo

echo
echo "--- amount over 1000 (5000): payment declines, watch the compensation chain react ---"
RESPONSE=$(curl -s --request POST http://localhost:9992/checkout \
  --header 'Content-Type: application/json' \
  --data '{"amount":5000.00}')
echo "$RESPONSE"
ORDER_2=$(echo "$RESPONSE" | grep -o '"orderId":"[^"]*"' | cut -d'"' -f4)

echo
echo "--- GET /orders/$ORDER_2 (expect CANCELLED, timeline Reserved->PaymentFailed->Released->Cancelled) ---"
curl -s http://localhost:9992/orders/$ORDER_2 ; echo
