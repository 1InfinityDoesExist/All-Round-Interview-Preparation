#!/usr/bin/env bash

BASE="http://localhost:9952"
KEYS="order-1 order-2 order-3 order-4 order-5 order-6 order-7 order-8 order-9 order-10 order-11 order-12"

echo "--- adding 3 nodes: node-A, node-B, node-C ---"
curl --silent -X POST "$BASE/ring/nodes/node-A"; echo
curl --silent -X POST "$BASE/ring/nodes/node-B"; echo
curl --silent -X POST "$BASE/ring/nodes/node-C"; echo

echo ""
echo "--- looking up 12 keys against the 3-node ring ---"
for key in $KEYS; do
  curl --silent "$BASE/ring/lookup/$key"; echo
done

echo ""
echo "--- adding a 4th node, node-D, WITHOUT removing anything else ---"
curl --silent -X POST "$BASE/ring/nodes/node-D"; echo

echo ""
echo "--- looking up the SAME 12 keys again ---"
echo "--- compare against the run above: only a small fraction should have moved to node-D, ---"
echo "--- everything else should map to the exact same node as before ---"
for key in $KEYS; do
  curl --silent "$BASE/ring/lookup/$key"; echo
done

echo ""
echo "--- demonstrate 404 on removing an unknown node, and 409 on re-adding a node that already exists ---"
curl --silent --write-out '\nHTTP %{http_code}\n' -X DELETE "$BASE/ring/nodes/node-Z"
curl --silent --write-out '\nHTTP %{http_code}\n' -X POST "$BASE/ring/nodes/node-A"

echo ""
echo "--- removing node-D again to leave the ring clean ---"
curl --silent -X DELETE "$BASE/ring/nodes/node-D"; echo
