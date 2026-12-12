#!/usr/bin/env bash

curl --request POST http://localhost:8102/orders \
  --header 'Content-Type: application/json' \
  --data '{"customerId":"customer-1","customerName":"Asha","items":[{"product":"Java Book","quantity":2,"unitPrice":499.00},{"product":"Notebook","quantity":1,"unitPrice":99.00}]}'
