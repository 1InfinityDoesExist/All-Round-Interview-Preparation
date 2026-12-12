#!/usr/bin/env bash

curl --request POST http://localhost:9103/api/pecs \
  --header 'Content-Type: application/json' \
  --data '{"integers":[1,2,3]}'

curl --request POST http://localhost:9103/api/pecs \
  --header 'Content-Type: application/json' \
  --data '{"integers":[]}'
