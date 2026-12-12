#!/usr/bin/env bash

curl --request POST http://localhost:8101/accounts/scenario \
  --header 'Content-Type: application/json' \
  --data '{"owner":"Ravi","openingBalance":5000,"deposit":500,"withdrawal":1000}'

curl --request POST http://localhost:8101/accounts/scenario \
  --header 'Content-Type: application/json' \
  --data '{"owner":"Ravi","openingBalance":5000,"deposit":-500,"withdrawal":1000}'

curl --request POST http://localhost:8101/accounts/scenario \
  --header 'Content-Type: application/json' \
  --data '{"owner":"Ravi","openingBalance":5000,"deposit":500,"withdrawal":6000}'
