#!/usr/bin/env bash

curl http://localhost:8801/accounts/default

curl --request POST http://localhost:8801/accounts \
  --header 'Content-Type: application/json' \
  --data '{"owner":"Asha","balance":500}'

curl --request POST http://localhost:8801/accounts \
  --header 'Content-Type: application/json' \
  --data '{"owner":"","balance":-1}'
