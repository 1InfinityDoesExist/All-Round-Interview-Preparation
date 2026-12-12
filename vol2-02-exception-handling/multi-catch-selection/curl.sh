#!/usr/bin/env bash

curl 'http://localhost:9718/api/catch-selection?mode=file'
curl 'http://localhost:9718/api/catch-selection?mode=io'
curl 'http://localhost:9718/api/catch-selection?mode=sql'
