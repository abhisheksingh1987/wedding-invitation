#!/bin/bash
set -e

echo "Starting Wedding Invitation stack..."

docker-compose down --remove-orphans

docker-compose up --build


