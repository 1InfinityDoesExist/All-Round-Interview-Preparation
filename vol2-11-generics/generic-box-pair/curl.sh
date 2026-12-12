#!/usr/bin/env bash

curl --request POST http://localhost:9101/api/generic-types/string-box \
  --header 'Content-Type: application/json' \
  --data '{"value":"typed value"}'

curl --request POST http://localhost:9101/api/generic-types/integer-box \
  --header 'Content-Type: application/json' \
  --data '{"value":42}'

curl http://localhost:9101/api/generic-types/pair
