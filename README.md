# EventCraft - Event Management Tool

A Spring Boot application for managing events with different user roles (Admin, Organizer, Attendee).

## Project Structure

```
EventCraft/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/eventcraft/
│   │   │       ├── EventCraftApplication.java
│   │   │       ├── controller/
│   │   │       │   ├── AdminController.java
│   │   │       │   ├── AttendeeController.java
│   │   │       │   ├── AuthController.java
│   │   │       │   ├── OrganizerController.java
│   │   │       │   └── UserController.java
│   │   │       ├── model/
│   │   │       │   ├── Event.java
│   │   │       │   ├── Feedback.java
│   │   │       │   ├── Role.java
│   │   │       │   └── User.java
│   │   │       ├── repository/
│   │   │       │   ├── EventRepository.java
│   │   │       │   ├── FeedbackRepository.java
│   │   │       │   ├── TicketRepository.java
│   │   │       │   └── UserRepository.java
│   │   │       └── service/
│   │   │           ├── EventService.java
│   │   │           ├── FeedbackService.java
│   │   │           ├── TicketService.java
│   │   │           └── UserService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher
- Eclipse IDE

## Setup Instructions

### 1. Database Setup

1. Install MySQL and create a database:
```sql
CREATE DATABASE eventcraft;
```

2. Update the database credentials in `src/main/resources/application.properties`:
```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 2. Eclipse IDE Setup

1. Open Eclipse IDE
2. Import the project:
   - File → Import → Maven → Existing Maven Projects
   - Browse to the EventCraft folder
   - Select the project and click Finish

3. Wait for Maven to download dependencies

### 3. Run the Application

1. Right-click on `EventCraftApplication.java`
2. Select Run As → Java Application
3. The application will start on `http://localhost:8080/eventcraft`

## API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/signup` - User registration
- `POST /api/auth/logout` - User logout

### User Management
- `GET /api/user/profile?userId={id}` - Get user profile
- `PUT /api/user/profile?userId={id}` - Update user profile
- `DELETE /api/user/profile?userId={id}` - Delete user profile

### Organizer Functions
- `POST /api/organizer/event/create` - Create event
- `PUT /api/organizer/event/{eventId}` - Update event
- `DELETE /api/organizer/event/{eventId}` - Delete event
- `GET /api/organizer/me/events/scheduled?organizerId={id}` - Get my events
- `PATCH /api/organizer/me/events/{eventId}/toggle` - Toggle registration

### Attendee Functions
- `GET /api/attendee/events/all` - Get all available events
- `POST /api/attendee/event/{eventId}/book?userId={id}` - Book ticket
- `DELETE /api/attendee/ticket/{eventId}/cancel?userId={id}` - Cancel ticket
- `POST /api/attendee/event/{eventId}/feedback?userId={id}` - Give feedback
- `GET /api/attendee/me/events/booked?userId={id}` - Get my tickets

### Admin Functions
- `GET /api/admin/users/all` - Get all users
- `PATCH /api/admin/users/{userId}/report` - Report user
- `PATCH /api/admin/users/{userId}/promote` - Promote user
- `GET /api/admin/me/analytics` - Get analytics

## Sample API Usage

### Register a new user
```bash
curl -X POST http://localhost:8080/eventcraft/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "password": "password123",
    "role": "ATTENDEE"
  }'
```

### Login
```bash
curl -X POST http://localhost:8080/eventcraft/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

### Create an event (as organizer)
```bash
curl -X POST http://localhost:8080/eventcraft/api/organizer/event/create \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Tech Conference 2024",
    "description": "Annual technology conference",
    "startDate": "2024-06-01T09:00:00",
    "endDate": "2024-06-01T17:00:00",
    "scheduledBy": 1,
    "type": "Conference",
    "price": 100.0
  }'
```

## Database Schema

The application will automatically create the following tables:
- `users` - User information
- `events` - Event details
- `tickets` - Ticket bookings
- `feedbacks` - User feedback

## Notes

- No security configuration is implemented as requested
- Password is stored in plain text (not recommended for production)
- All endpoints are accessible without authentication
- The application uses H2 database for development by default, but MySQL is configured

<<<<<<< HEAD
<<<<<<< HEAD





=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)


