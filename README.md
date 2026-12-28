# Hospital Appointment System

A RESTful Hospital Appointment Management System built using **Java 21** and **Spring Boot 3.5.6**. This application provides backend APIs for patient registration, doctor management, appointment booking, appointment retrieval, and cancellation.

## 1. Project Overview

The Hospital Appointment System is a backend application developed using Spring Boot. It follows a layered architecture that separates controllers, services, repositories, entities, and exception handling.

The application allows users to register patients, manage doctors, book appointments, and handle duplicate bookings and invalid appointment IDs with meaningful exception messages.

## 2. Features

- Register new patients.
- Retrieve patient records.
- Register doctors.
- Retrieve doctor records.
- Book appointments.
- View all appointments.
- Retrieve appointments using appointment IDs.
- Cancel appointments.
- Detect duplicate appointment bookings.
- Handle invalid appointment IDs.
- Validate incoming request data.
- Display meaningful exception messages.

## 3. Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot 3.5.6 | Application framework |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | Object-relational mapping |
| H2 Database | In-memory database |
| Maven | Dependency and build management |
| Postman | API testing |

## 4. Project Structure

```text
Hospital-Appointment-System/
│
├── docs/
│   └── TESTING-SUMMARY.md
│
├── src/
│   └── main/
│       ├── java/com/hospital/app/
│       │   ├── controller/
│       │   ├── entity/
│       │   ├── exception/
│       │   ├── repository/
│       │   ├── service/
│       │   └── HospitalAppointmentApplication.java
│       │
│       └── resources/
│           └── application.properties
│
├── .gitignore
├── README.md
└── pom.xml
```

## 5. Prerequisites

- JDK 21 or later
- IntelliJ IDEA or another Java IDE
- Maven
- Postman

## 6. Installation and Setup

### Clone the Repository

```bash
git clone https://github.com/Gurwinder-5281/Hospital-Appointment-System.git
```

### Open Project

Open the downloaded project in IntelliJ IDEA and allow Maven to load the dependencies.

### Run the Application

```bash
mvn spring-boot:run
```

The application runs at:

```text
http://localhost:8080
```

## 7. REST API Endpoints

### Patient APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/patients` | Register a patient |
| GET | `/api/patients` | Retrieve all patients |
| GET | `/api/patients/{id}` | Retrieve patient by ID |

### Doctor APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/doctors` | Register a doctor |
| GET | `/api/doctors` | Retrieve all doctors |
| GET | `/api/doctors/{id}` | Retrieve doctor by ID |

### Appointment APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/appointments/book?patientId={id}&doctorId={id}` | Book an appointment |
| GET | `/api/appointments` | Retrieve all appointments |
| GET | `/api/appointments/{id}` | Retrieve appointment by ID |
| GET | `/api/appointments/patient/{patientId}` | Retrieve patient appointments |
| GET | `/api/appointments/doctor/{doctorId}?date=YYYY-MM-DD` | Retrieve doctor appointments by date |
| PATCH | `/api/appointments/{id}/cancel` | Cancel an appointment |

## 8. Appointment Request Example

**POST:** `/api/appointments/book?patientId=1&doctorId=1`

Request Body:

```json
{
  "appointmentDate": "2027-01-15",
  "appointmentTime": "10:30:00",
  "reason": "Regular health checkup"
}
```

## 9. Exception Handling

The application handles different exceptions, including:

- Duplicate patient registration.
- Duplicate appointment booking.
- Invalid patient IDs.
- Invalid doctor IDs.
- Invalid appointment IDs.
- Validation errors.

Meaningful HTTP error responses are returned to help identify problems.

## 10. API Testing

The application APIs were tested using Postman.

The following scenarios were tested:

1. Patient registration.
2. Doctor registration.
3. Appointment booking.
4. Duplicate appointment booking.
5. Invalid appointment ID.
6. Appointment retrieval.
7. Appointment cancellation.
8. Exception message handling.

Refer to `docs/TESTING-SUMMARY.md` for testing details.

## 11. Database Configuration

The application uses an H2 in-memory database.

Database records are temporary and are reset when the application restarts.

## 12. Future Enhancements

- Add a web-based frontend.
- Implement user authentication.
- Add doctor and patient login.
- Integrate a permanent database.
- Add appointment notifications.
- Improve appointment management.

## 13. Conclusion

The Hospital Appointment System demonstrates the development of RESTful APIs using Java and Spring Boot. It provides essential hospital appointment management operations with validation and exception handling.

**GitHub Repository:**  
https://github.com/Gurwinder-5281/Hospital-Appointment-System
