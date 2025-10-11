@echo off
echo Starting EventCraft Microservices...

echo.
echo Starting Eureka Server...
start "Eureka Server" cmd /k "mvn spring-boot:run -Dspring-boot.run.main-class=com.eventcraft.eureka.EurekaServerApplication -Dspring-boot.run.profiles=eureka"

timeout /t 15 /nobreak > nul

echo.
echo Starting Config Server...
start "Config Server" cmd /k "mvn spring-boot:run -Dspring-boot.run.main-class=com.eventcraft.configserver.ConfigServerApplication -Dspring-boot.run.profiles=configserver"

timeout /t 15 /nobreak > nul

echo.
echo Starting API Gateway...
start "API Gateway" cmd /k "mvn spring-boot:run -Dspring-boot.run.main-class=com.eventcraft.gateway.GatewayApplication -Dspring-boot.run.profiles=gateway"

timeout /t 15 /nobreak > nul

echo.
echo Starting EventCraft Service...
start "EventCraft Service" cmd /k "mvn spring-boot:run -Dspring-boot.run.main-class=com.eventcraft.EventCraftApplication"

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


