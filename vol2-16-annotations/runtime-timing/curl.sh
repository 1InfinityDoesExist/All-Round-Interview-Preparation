#!/usr/bin/env bash

curl --request POST http://localhost:9601/api/timed-actions/sum

curl --request POST http://localhost:9601/api/timed-actions/missing
