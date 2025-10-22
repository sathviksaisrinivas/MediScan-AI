#!/bin/bash
set -e
# Build backend (mvn package)
cd backend
mvn -DskipTests package
cd ..
# Build frontend container or leave to docker-compose
echo 'Built backend jar at backend/target/mediscan-backend-0.1.0.jar (check)'