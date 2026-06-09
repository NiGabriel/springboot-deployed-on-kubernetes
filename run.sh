#!/bin/bash

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
BACKEND_DIR="$SCRIPT_DIR/bookmark-backend"
DC_FILE="$SCRIPT_DIR/docker-compose.yml"

function build_api() {
  echo "Building backend..."
  cd "$BACKEND_DIR" || exit 1
  ./mvnw clean package -DskipTests
  cd "$SCRIPT_DIR" || exit 1
}

function start_infra() {
  echo "Starting infra containers...."
  docker-compose -f "$DC_FILE" up -d
  docker-compose -f "$DC_FILE" logs -f
}

function stop_infra() {
  echo "Stopping infra containers...."
  docker-compose -f "$DC_FILE" stop
}

function start() {
  build_api
  echo "Starting all containers...."
  docker-compose -f "$DC_FILE" up --build -d
  docker-compose -f "$DC_FILE" logs -f
}

function stop() {
  echo "Stopping all containers...."
  docker-compose -f "$DC_FILE" stop
  docker-compose -f "$DC_FILE" rm -f
}

function restart() {
  stop
  sleep 3
  start
}

action="start"

if [[ "$#" -ne 0 ]]; then
  action=$1
fi

eval "$action"