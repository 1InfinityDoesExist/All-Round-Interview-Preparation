#!/usr/bin/env bash

curl --request POST http://localhost:9204/api/ranges \
  --header 'Content-Type: application/json' \
  --data '{"lower":2,"upper":8}'

curl --request POST http://localhost:9204/api/ranges \
  --header 'Content-Type: application/json' \
  --data '{"lower":8,"upper":2}'
