#!/bin/bash
echo "Stopping app (Ctrl+C if running)..."
docker compose down -v
docker system prune -f
echo "Cleanup done."