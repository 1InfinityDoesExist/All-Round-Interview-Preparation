#!/usr/bin/env bash

curl --request POST 'http://localhost:9716/api/transfers?accountId=A-42&balance=100&amount=80'
curl --request POST 'http://localhost:9716/api/transfers?accountId=A-42&balance=100&amount=150'
