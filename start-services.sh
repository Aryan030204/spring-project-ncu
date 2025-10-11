#!/bin/bash

echo "Starting EventCraft Microservices Architecture..."

echo ""
echo "Starting Eureka Server..."
java -jar target/eventcraft-1.0.0.jar --spring.profiles.active=eureka-server &
EUREKA_PID=$!

sleep 10

echo ""
echo "Starting Config Server..."
java -jar target/eventcraft-1.0.0.jar --spring.profiles.active=config-server &
CONFIG_PID=$!

sleep 10

echo ""
echo "Starting API Gateway..."
java -jar target/eventcraft-1.0.0.jar --spring.profiles.active=gateway &
GATEWAY_PID=$!

sleep 10

echo ""
echo "Starting EventCraft Service..."
java -jar target/eventcraft-1.0.0.jar --spring.profiles.active=default &
SERVICE_PID=$!

echo ""
echo "All services started!"
echo ""
echo "Service URLs:"
echo "- Eureka Server: http://localhost:8761"
echo "- Config Server: http://localhost:8888"
echo "- API Gateway: http://localhost:8080"
echo "- EventCraft Service: http://localhost:8081"
echo ""
echo "Press Ctrl+C to stop all services"

# Function to cleanup processes on exit
cleanup() {
    echo ""
    echo "Stopping all services..."
    kill $EUREKA_PID $CONFIG_PID $GATEWAY_PID $SERVICE_PID 2>/dev/null
    exit
}

# Set trap to cleanup on script exit
trap cleanup SIGINT SIGTERM

# Wait for user to stop services
wait


