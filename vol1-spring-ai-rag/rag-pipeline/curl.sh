#!/usr/bin/env bash

curl --max-time 120 --request POST http://localhost:9999/ask \
  --header 'Content-Type: application/json' \
  --data '{"question":"How long is the warranty on hiking boots?"}'

echo

curl --max-time 120 --request POST http://localhost:9999/ask \
  --header 'Content-Type: application/json' \
  --data '{"question":"What is the name of the company'"'"'s CEO?"}'

echo
