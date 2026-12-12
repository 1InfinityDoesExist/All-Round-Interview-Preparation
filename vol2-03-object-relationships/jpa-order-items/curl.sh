#!/usr/bin/env bash

curl --request POST http://localhost:8305/orders \
  --header 'Content-Type: application/json' \
  --data '{"products":["Java Book","Notebook"]}'

curl http://localhost:8305/orders/1

curl --request DELETE http://localhost:8305/orders/1/items/1
