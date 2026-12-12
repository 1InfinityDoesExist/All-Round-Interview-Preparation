#!/usr/bin/env bash

curl 'http://localhost:9713/api/exception-chain?mode=preserve'
curl 'http://localhost:9713/api/exception-chain?mode=drop'
