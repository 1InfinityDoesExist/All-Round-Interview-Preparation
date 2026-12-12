#!/usr/bin/env bash

curl --request POST http://localhost:8306/enrollments \
  --header 'Content-Type: application/json' \
  --data '{"student":"Asha","courses":["Core Java","Spring Boot"]}'
