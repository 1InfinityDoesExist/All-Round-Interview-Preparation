#!/usr/bin/env bash

curl --request POST http://localhost:9004/api/captures \
  --header 'Content-Type: application/json' \
  --data '{"initialValue":10,"mutatedObjectValue":20}'

curl --request POST http://localhost:9004/api/captures \
  --header 'Content-Type: application/json' \
  --data '{"initialValue":-1,"mutatedObjectValue":20}'
