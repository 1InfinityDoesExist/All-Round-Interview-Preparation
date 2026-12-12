#!/usr/bin/env bash

curl --request POST http://localhost:8502/money/add \
  --header 'Content-Type: application/json' \
  --data '{"left":"0.1","right":"0.2"}'
