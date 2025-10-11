@echo off
echo Starting EventCraft Microservices Architecture...

echo.
echo Starting Eureka Server...
start "Eureka Server" cmd /k "java -jar target/eventcraft-1.0.0.jar --spring.profiles.active=eureka-server"

timeout /t 10 /nobreak > nul

echo.
echo Starting Config Server...
start "Config Server" cmd /k "java -jar target/eventcraft-1.0.0.jar --spring.profiles.active=config-server"

timeout /t 10 /nobreak > nul

echo.
echo Starting API Gateway...
start "API Gateway" cmd /k "java -jar target/eventcraft-1.0.0.jar --spring.profiles.active=gateway"

timeout /t 10 /nobreak > nul

echo.
echo Starting EventCraft Service...
start "EventCraft Service" cmd /k "java -jar target/eventcraft-1.0.0.jar --spring.profiles.active=default"

echo.
echo All services started!
echo.
echo Service URLs:
echo - Eureka Server: http://localhost:8761
echo - Config Server: http://localhost:8888
echo - API Gateway: http://localhost:8080
echo - EventCraft Service: http://localhost:8081
echo.
pause


