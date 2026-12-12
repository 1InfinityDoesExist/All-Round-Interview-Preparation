#!/usr/bin/env bash

echo "Six calls through the load-balanced caller -- watch the port alternate 9967/9968:"
for i in 1 2 3 4 5 6; do
  curl -s http://localhost:9966/call-backend; echo
done
