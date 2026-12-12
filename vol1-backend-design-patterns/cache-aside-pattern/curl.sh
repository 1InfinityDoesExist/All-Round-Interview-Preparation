#!/usr/bin/env bash

echo "--- first call: cache miss, hits the (artificially slow) database ---"
curl http://localhost:9913/products/1
echo
echo "--- second call: cache hit, and noticeably faster ---"
curl http://localhost:9913/products/1
echo
echo "--- update the price: this evicts the cache entry ---"
curl --request PUT http://localhost:9913/products/1/price \
  --header 'Content-Type: application/json' \
  --data '129.99'
echo
echo "--- next read is a miss again, and returns the fresh price ---"
curl http://localhost:9913/products/1
