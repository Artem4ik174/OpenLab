#!/bin/sh
set -ex;

cd /app

#exec sed -i 's/\r$//' gradlew && chmod +x gradlew
exec /app/gradlew dependencies --no-daemon
exec /app/gradlew bootRun --no-daemon