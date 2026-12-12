#!/usr/bin/env bash

echo "--- bucket capacity is 5, refill is 1 token/second ---"
echo "--- firing 7 requests back to back for client 'alice' ---"

for i in 1 2 3 4 5 6 7; do
  echo "request $i:"
  curl --silent --write-out '\nHTTP %{http_code}\n\n' http://localhost:9951/api/resource/alice
done

echo "--- a different client, 'bob', has its own independent bucket ---"
curl --silent --write-out '\nHTTP %{http_code}\n\n' http://localhost:9951/api/resource/bob

echo "--- waiting 3 seconds for alice's bucket to refill a few tokens ---"
sleep 3

echo "request after refill:"
curl --silent --write-out '\nHTTP %{http_code}\n' http://localhost:9951/api/resource/alice
