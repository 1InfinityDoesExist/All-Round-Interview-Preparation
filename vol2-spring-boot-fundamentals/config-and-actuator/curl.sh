#!/usr/bin/env bash

echo "Health:"
curl http://localhost:9935/actuator/health
echo

echo "Info (includes the custom InfoContributor's 'demo' block):"
curl http://localhost:9935/actuator/info
echo

echo "Metrics (index of available metric names):"
curl http://localhost:9935/actuator/metrics
echo

echo "A specific metric:"
curl http://localhost:9935/actuator/metrics/jvm.memory.used
echo

echo "Not exposed -- expect 404, since only health,info,metrics are in the include list:"
curl --include http://localhost:9935/actuator/env
echo
