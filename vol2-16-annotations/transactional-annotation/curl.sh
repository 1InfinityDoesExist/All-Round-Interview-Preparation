#!/usr/bin/env bash

curl --request POST 'http://localhost:9606/api/transactions?mode=success'

curl --request POST 'http://localhost:9606/api/transactions?mode=failure'

curl --request POST 'http://localhost:9606/api/transactions?mode=self'

curl --request POST 'http://localhost:9606/api/transactions?mode=unknown'
