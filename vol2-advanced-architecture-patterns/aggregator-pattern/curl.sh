#!/usr/bin/env bash

echo "--- combined dashboard: profile + orders + recommendations in one response ---"
curl http://localhost:9982/dashboard/42
echo
echo
echo "Check totalElapsedMillis above: it should be close to ~150ms (the slowest of the"
echo "3 simulated calls: 150ms + 100ms + 80ms), NOT close to sumOfIndividualLatenciesMillis"
echo "(~330ms) -- that gap is the proof the 3 downstream calls ran in parallel, not in sequence."
