#!/usr/bin/env bash

curl --request POST 'http://localhost:9003/api/handlers/unsafe/profile?kilobytes=64'

curl --request POST 'http://localhost:9003/api/handlers/safe/settings?kilobytes=64'

curl http://localhost:9003/api/handlers

curl --request DELETE http://localhost:9003/api/handlers/profile

curl --request POST 'http://localhost:9003/api/handlers/unsafe/too-large?kilobytes=1000'
