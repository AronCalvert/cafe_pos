#!/bin/bash

docker compose down
./mmvnw clean package -DskipTests
./mvnw clean package -DskipTests
docker build -t cafe-pos 
docker compose up
