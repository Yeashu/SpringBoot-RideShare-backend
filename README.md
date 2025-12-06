# RideShare Backend

A simple ride-sharing backend built with Spring Boot and MongoDB for educational purposes. This project demonstrates clean architecture, JWT authentication, input validation, and global exception handling.

## Features
- **User Registration & Login** (JWT-based authentication)
- **Role-based Access**: User (passenger) and Driver
- **Request a Ride**: Passengers can request rides
- **Driver Ride Management**: Drivers can view and accept ride requests
- **Ride Completion**: Both users and drivers can complete rides
- **Input Validation**: DTOs use Jakarta validation
- **Global Exception Handling**

## Tech Stack
- Java 21+
- Spring Boot
- MongoDB
- Spring Security (JWT)

## Folder Structure
```
src/main/java/org/example/rideshare/
├── model/
├── repository/
├── service/
├── controller/
├── config/
├── dto/
├── exception/
└── util/
```

## API Endpoints
| Role         | Endpoint                                 | Action           |
|--------------|------------------------------------------|------------------|
| Public       | POST /api/auth/register                  | Register user    |
| Public       | POST /api/auth/login                     | Login, get token |
| User         | POST /api/v1/rides                       | Request ride     |
| User         | GET /api/v1/user/rides                   | My rides         |
| Driver       | GET /api/v1/driver/rides/requests        | Pending rides    |
| Driver       | POST /api/v1/driver/rides/{id}/accept    | Accept ride      |
| User/Driver  | POST /api/v1/rides/{id}/complete         | Complete ride    |

## Quick Start
1. **Clone the repo**
2. **Configure MongoDB** in `src/main/resources/application.properties`
3. **Run the app**:
   ```sh
   ./mvnw spring-boot:run
   ```
4. **Test endpoints** using Postman or curl (see below)

## Example curl Commands
Register User:
```sh
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"john","password":"1234","role":"ROLE_USER"}'
```
Login:
```sh
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"john","password":"1234"}'
```
Request Ride:
```sh
curl -X POST http://localhost:8081/api/v1/rides \
  -H "Authorization: Bearer <token>" \
  -d '{"pickupLocation":"A","dropLocation":"B"}'
```

## Notes
- Passwords are stored securely using BCrypt.
- All protected endpoints require a JWT in the `Authorization` header.
- Input validation and error responses follow best practices for clarity.

---