#!/usr/bin/env bash
curl --request POST http://localhost:9401/api/functions --header 'Content-Type: application/json' --data '{"values":[" alpha ","","beta","a very long value"],"maximumLength":8}'
curl --request POST http://localhost:9401/api/functions --header 'Content-Type: application/json' --data '{"values":null,"maximumLength":8}'
