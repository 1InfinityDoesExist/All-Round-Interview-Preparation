#!/usr/bin/env bash

echo "-- force 4 failures to trip the breaker OPEN (minimum-number-of-calls=4, failure-rate-threshold=50%) --"
for i in 1 2 3 4; do
  curl -s "http://localhost:9965/inventory/sku-1?fail=true"; echo
done

echo "-- circuit state (expect OPEN) --"
curl -s http://localhost:9965/circuit-state; echo

echo "-- calls now short-circuit straight to the fallback, no downstream attempt --"
curl -s "http://localhost:9965/inventory/sku-1"; echo

echo "-- wait 5s (wait-duration-in-open-state) for HALF_OPEN trial calls, then a real (non-forced) call --"
sleep 6
curl -s "http://localhost:9965/inventory/sku-1"; echo
curl -s http://localhost:9965/circuit-state; echo
