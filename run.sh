#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$ROOT_DIR"

FRONTEND_DIR="contact-app-frontend"
BACKEND_DIR="contact_app"

echo "Frontend: install + build"
cd "$FRONTEND_DIR"

if [ -f package-lock.json ]; then
  npm ci
else
  npm install
fi

npm run build

echo "Backend: clean build"
cd "../$BACKEND_DIR"
./gradlew clean build

echo "Start backend"
JAR_PATH="$(ls -1 build/libs/contact_app-*.jar | grep -v plain)"

if [ -z "$JAR_PATH" ]; then
  echo "No runnable Spring Boot JAR found!"
  exit 1
fi

java -jar "$JAR_PATH"
