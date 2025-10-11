# EventCraft Microservices Architecture

This project implements a microservices architecture for EventCraft using Spring Cloud components including Config Server, API Gateway, and Service Discovery.

## Architecture Overview

The EventCraft application is now structured as a microservices architecture with the following components:

### Core Services

1. **Eureka Server** (Port: 8761)
   - Service discovery and registration
   - Central registry for all microservices

2. **Config Server** (Port: 8888)
   - Centralized configuration management
   - Environment-specific configurations
   - Dynamic configuration updates

3. **API Gateway** (Port: 8080)
   - Single entry point for all client requests
   - Load balancing and routing
   - Circuit breaker pattern implementation
   - CORS configuration

4. **EventCraft Service** (Port: 8081)
   - Main business logic microservice
   - User management, event management, ticket booking
   - Database operations

## Service Endpoints

### API Gateway Routes (Port 8080)

All client requests should be made through the API Gateway:

- **Authentication**: `http://localhost:8080/api/auth/**`
- **User Management**: `http://localhost:8080/api/user/**`
- **Organizer Operations**: `http://localhost:8080/api/organizer/**`
- **Attendee Operations**: `http://localhost:8080/api/attendee/**`
- **Admin Operations**: `http://localhost:8080/api/admin/**`
- **Event Operations**: `http://localhost:8080/api/events/**`
- **Health Check**: `http://localhost:8080/health`

### Direct Service Access (for debugging)

- **Eureka Dashboard**: `http://localhost:8761`
- **Config Server**: `http://localhost:8888`
- **EventCraft Service**: `http://localhost:8081`

## Configuration Management

The Config Server manages configurations for different environments:

- **Development**: `eventcraft-service-dev.properties`
- **Production**: `eventcraft-service-prod.properties`
- **Testing**: `eventcraft-service-test.properties`

## Getting Started

### Prerequisites

- Java 8 or higher
- Maven 3.6 or higher

### Building the Application

```bash
mvn clean package
```

### Starting Services

#### Windows
```bash
start-services.bat
```

#### Linux/Mac
```bash
chmod +x start-services.sh
./start-services.sh
```

#### Manual Startup (in order)

1. **Start Eureka Server**:
   ```bash
   java -jar target/eventcraft-1.0.0.jar --spring.profiles.active=eureka-server
   ```

2. **Start Config Server**:
   ```bash
   java -jar target/eventcraft-1.0.0.jar --spring.profiles.active=config-server
   ```

3. **Start API Gateway**:
   ```bash
   java -jar target/eventcraft-1.0.0.jar --spring.profiles.active=gateway
   ```

4. **Start EventCraft Service**:
   ```bash
   java -jar target/eventcraft-1.0.0.jar --spring.profiles.active=default
   ```

## API Documentation

### Authentication Endpoints

- `POST /api/auth/login` - User login
- `POST /api/auth/signup` - User registration
- `POST /api/auth/logout` - User logout

### User Management

- `GET /api/user/profile?userId={id}` - Get user profile
- `PUT /api/user/profile?userId={id}` - Update user profile
- `DELETE /api/user/profile?userId={id}` - Delete user profile

### Event Management (Organizer)

- `POST /api/organizer/event/create` - Create new event
- `PUT /api/organizer/event/{eventId}` - Update event
- `DELETE /api/organizer/event/{eventId}` - Delete event
- `GET /api/organizer/me/events/scheduled?organizerId={id}` - Get organizer's events
- `PATCH /api/organizer/me/events/{eventId}/toggle` - Toggle event registrations

### Attendee Operations

- `GET /api/attendee/events/all` - Get all available events
- `POST /api/attendee/event/{eventId}/book?userId={id}` - Book event ticket
- `DELETE /api/attendee/ticket/{eventId}/cancel?userId={id}` - Cancel ticket
- `POST /api/attendee/event/{eventId}/feedback?userId={id}` - Submit feedback
- `GET /api/attendee/me/events/booked?userId={id}` - Get booked events

### Admin Operations

- `GET /api/admin/users/all` - Get all users
- `PATCH /api/admin/users/{userId}/report` - Report user
- `PATCH /api/admin/users/{userId}/promote` - Promote user
- `GET /api/admin/me/analytics` - Get analytics data

## Features

### Circuit Breaker Pattern
- Automatic failure detection and recovery
- Prevents cascade failures
- Configurable thresholds and timeouts

### Load Balancing
- Automatic load distribution across service instances
- Health check integration

### Service Discovery
- Automatic service registration and discovery
- Dynamic service scaling support

### Configuration Management
- Environment-specific configurations
- Dynamic configuration updates
- Centralized configuration storage

## Monitoring and Health Checks

- **Eureka Dashboard**: Monitor registered services
- **Health Endpoints**: `/health` endpoint for service health status
- **Actuator Endpoints**: Built-in Spring Boot Actuator endpoints

## Development Notes

- All services register with Eureka for service discovery
- Configuration is managed centrally through Config Server
- API Gateway handles all external traffic and routing
- Circuit breaker pattern prevents service failures from cascading
- CORS is configured for cross-origin requests

## Troubleshooting

1. **Service Registration Issues**: Check Eureka Server is running and accessible
2. **Configuration Issues**: Verify Config Server is running and configurations are correct
3. **Gateway Routing Issues**: Check service names and routes in GatewayConfig
4. **Database Issues**: Verify database connectivity and configuration

## Future Enhancements

- Add distributed tracing with Sleuth and Zipkin
- Implement API rate limiting
- Add authentication and authorization at gateway level
- Implement distributed caching with Redis
- Add monitoring and alerting with Micrometer and Prometheus


