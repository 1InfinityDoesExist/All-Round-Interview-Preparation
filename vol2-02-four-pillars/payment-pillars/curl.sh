#!/usr/bin/env bash

curl --request POST http://localhost:8201/payments \
  --header 'Content-Type: application/json' \
  --data '{"method":"UPI","credential":"asha@bank","amount":499.00}'

curl --request POST http://localhost:8201/payments \
  --header 'Content-Type: application/json' \
  --data '{"method":"CARD","credential":"4111111111111111","amount":799.00}'
