#!/usr/bin/env bash

curl --request POST http://localhost:9201/api/enums/evaluate \
  --header 'Content-Type: application/json' \
  --data '{"status":"ACTIVE","operation":"PLUS","left":3,"right":4}'

curl --request POST http://localhost:9201/api/enums/evaluate \
  --header 'Content-Type: application/json' \
  --data '{"status":"active","operation":"PLUS","left":3,"right":4}'
