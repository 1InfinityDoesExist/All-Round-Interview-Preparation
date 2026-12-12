#!/usr/bin/env bash

echo "--- product 1: first call is a MISS (falls through to DB), note servedByPartition ---"
curl http://localhost:9985/products/1
echo

echo "--- product 1 again: now a HIT, served by the SAME partition as above ---"
curl http://localhost:9985/products/1
echo

echo "--- product 2 and product 3: different keys, watch servedByPartition change ---"
curl http://localhost:9985/products/2
echo
curl http://localhost:9985/products/3
echo

echo "--- product 1 one more time: still routes to its original partition, proving deterministic routing ---"
curl http://localhost:9985/products/1
echo

echo "--- observability view: how many keys each simulated cache node currently owns ---"
curl http://localhost:9985/cache/partitions
echo
