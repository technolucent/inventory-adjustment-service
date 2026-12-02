#!/bin/bash
set -e
echo "Starting Postgres..."
docker compose up -d
sleep 5
echo "Starting app..."
mvn spring-boot:run