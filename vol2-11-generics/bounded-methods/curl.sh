#!/usr/bin/env bash

curl --request POST http://localhost:9102/api/generic-methods \
  --header 'Content-Type: application/json' \
  --data '{"names":["Asha","Ben"],"scores":[8,3,11]}'

curl --request POST http://localhost:9102/api/generic-methods \
  --header 'Content-Type: application/json' \
  --data '{"names":[],"scores":[]}'

curl --request POST http://localhost:9102/api/generic-methods \
  --header 'Content-Type: application/json' \
  --data '{"names":["Asha"],"scores":[8,null]}'
