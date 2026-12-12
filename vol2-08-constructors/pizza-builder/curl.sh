#!/usr/bin/env bash

curl --request POST http://localhost:8806/pizzas \
  --header 'Content-Type: application/json' \
  --data '{"size":12,"cheese":true,"olives":true,"mushrooms":false}'

curl --request POST http://localhost:8806/pizzas \
  --header 'Content-Type: application/json' \
  --data '{"size":2,"cheese":true,"olives":false,"mushrooms":false}'
