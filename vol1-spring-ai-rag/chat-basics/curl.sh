#!/usr/bin/env bash

curl --max-time 120 --request POST http://localhost:9998/chat \
  --header 'Content-Type: application/json' \
  --data '{"message":"What is the capital of France?"}'

echo

curl --max-time 120 --request POST http://localhost:9998/chat/structured \
  --header 'Content-Type: application/json' \
  --data '{"message":"My name is Alex and I am 30 years old"}'

echo
