#!/usr/bin/env bash

curl --request POST 'http://localhost:8904/api/leaks/cache/session-1?kilobytes=32'

curl http://localhost:8904/api/leaks/status

curl --request DELETE http://localhost:8904/api/leaks/cache/session-1

curl --request POST http://localhost:8904/api/leaks/listeners/audit

curl http://localhost:8904/api/leaks/status

curl --request DELETE http://localhost:8904/api/leaks/listeners/audit

curl --request POST 'http://localhost:8904/api/leaks/cache/too-large?kilobytes=1000'
