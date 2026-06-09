#!/bin/bash

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
dc_infra="$SCRIPT_DIR/docker-compose.yml"

function build_api() {
    ./mvnw clean package -DskipTests
    cd ..
}

function start_infra() {
  echo "Starting infra containers...."
  docker-compose -f ${dc_infra} up -d
  docker-compose -f ${dc_infra} logs -f
}

function stop_infra() {
    echo "Stopping infra docker containers...."
    docker-compose -f ${dc_infra} stop
    docker-compose if ${dc_infra} logs -f
}

function start() {
    build_api
    echo "Starting all docker containers...."
    docker-compose -f ${dc_infra} up --build -d
    docker-compose -f ${dc_infra} logs -f
}

function stop() {
    echo "Stopping all docker containers...."
    docker-compose -f ${dc_infra} stop
    docker-compose -f ${dc_infra} rm -f
}

function restart() {
    stop
    sleep 3
    start
}

action="start"

if [[ "$#" != "0" ]]
then
    action=$@
fi

eval ${action}