# 🏥 Hospital Appointment Booking System

A full-stack **Spring Boot REST API** for managing hospital appointments, doctors, and patients — with **JWT authentication**, **role-based access control**, **MySQL**, and **Swagger UI docs**.

---

## 🧱 Tech Stack

| Layer          | Technology                  |
|----------------|-----------------------------|
| Language       | Java 17                     |
| Framework      | Spring Boot 3.2.3           |
| Security       | Spring Security + JWT       |
| Database       | MySQL 8                     |
| ORM            | Spring Data JPA / Hibernate |
| Documentation  | Swagger UI (SpringDoc)      |
| Build Tool     | Maven                       |
| Utilities      | Lombok                      |

---

## 📁 Project Structure

```
src/main/java/com/healthcare/appointment/
│
├── HospitalAppointmentApplication.java   ← App entry point
│
├── model/                                ← JPA entities (database tables)
│   ├── User.java
│   ├── Doctor.java
│   ├── Patient.java
│   ├── Appointment.java
│   └── enums/
│       ├── Role.java                     ← ADMIN, DOCTOR, PATIENT
│       └── AppointmentStatus.java        ← PENDING, CONFIRMED, CANCELLED, COMPLETED
│
├── dto/                                  ← Data Transfer Objects (API payloads)
│   ├── LoginRequest.java
│   ├── RegisterRequest.java
│   ├── JwtResponse.java
│   ├── AppointmentRequest.java
│   └── AppointmentResponse.java
│
├── repository/                           ← Database access layer
│   ├── UserRepository.java
│   ├── DoctorRepository.java
│   ├── PatientRepository.java
│   └── AppointmentRepository.java
│
├── service/                              ← Business logic layer
│   ├── AuthService.java
│   ├── DoctorService.java
│   ├── PatientService.java
│   └── AppointmentService.java
│
├── controller/                           ← REST API endpoints
│   ├── AuthController.java
│   ├── DoctorController.java
│   ├── PatientController.java
│   └── AppointmentController.java
│
├── security/                             ← JWT + Spring Security
│   ├── JwtUtil.java
│   ├── JwtAuthenticationFilter.java
│   └── UserDetailsServiceImpl.java
│
└── config/                               ← Configuration classes
    ├── SecurityConfig.java
    ├── SwaggerConfig.java
    └── GlobalExceptionHandler.java
```

---

## ⚙️ Setup Instructions

### Prerequisites
- Java 17+
- Maven 3.6+
- MySQL 8+ (running locally)

### Step 1 — Configure MySQL

Open `src/main/resources/application.properties` and update:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### Step 2 — Run the application

```bash
# From the project root directory
mvn spring-boot:run
```

The app will start on **http://localhost:8080**

### Step 3 — Explore the API

Open **Swagger UI**: http://localhost:8080/swagger-ui/index.html

---

## 🔑 Authentication Flow

### 1. Register a user
```http
POST /api/auth/register
Content-Type: application/json

{
  "username": "drsmith",
  "email": "drsmith@hospital.com",
  "password": "secret123",
  "role": "DOCTOR",
  "name": "Dr. Smith",
  "specialization": "Cardiology",
  "hospital": "Apollo Hospital",
  "phone": "9876543210"
}
```

### 2. Login to get JWT token
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "drsmith",
  "password": "secret123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "username": "drsmith",
  "role": "DOCTOR"
}
```

### 3. Use the token in subsequent requests
```http
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```

---

## 📋 API Endpoints

### Auth
| Method | Endpoint             | Access  | Description        |
|--------|----------------------|---------|--------------------|
| POST   | /api/auth/register   | Public  | Register user      |
| POST   | /api/auth/login      | Public  | Login, get JWT     |

### Doctors
| Method | Endpoint                              | Access          | Description                  |
|--------|---------------------------------------|-----------------|------------------------------|
| GET    | /api/doctors                          | All             | List all doctors             |
| GET    | /api/doctors/{id}                     | All             | Get doctor by ID             |
| GET    | /api/doctors/available                | All             | List available doctors       |
| GET    | /api/doctors/specialization/{name}    | All             | Filter by specialization     |
| PUT    | /api/doctors/{id}                     | ADMIN, DOCTOR   | Update doctor profile        |
| DELETE | /api/doctors/{id}                     | ADMIN           | Delete doctor                |

### Appointments
| Method | Endpoint                              | Access           | Description                 |
|--------|---------------------------------------|------------------|-----------------------------|
| POST   | /api/appointments/book                | PATIENT, ADMIN   | Book new appointment        |
| GET    | /api/appointments                     | ADMIN            | List all appointments       |
| GET    | /api/appointments/doctor/{doctorId}   | DOCTOR, ADMIN    | Doctor's appointments       |
| GET    | /api/appointments/patient/{patientId} | PATIENT, ADMIN   | Patient's appointments      |
| PATCH  | /api/appointments/{id}/status         | DOCTOR, ADMIN    | Update status               |
| PATCH  | /api/appointments/{id}/cancel         | All              | Cancel appointment          |
| DELETE | /api/appointments/{id}                | ADMIN            | Delete appointment          |

---

## 🚀 Push to GitHub

```bash
# 1. Initialize git in the project folder
git init

# 2. Stage all files
git add .

# 3. First commit
git commit -m "feat: initial Hospital Appointment Booking System with JWT auth"

# 4. Create a new repo on GitHub (https://github.com/new), then:
git remote add origin https://github.com/YOUR_USERNAME/hospital-appointment.git
git branch -M main
git push -u origin main
```

---

## 📚 Key Concepts Learned

| Concept              | Where it's used                         |
|----------------------|-----------------------------------------|
| REST APIs            | All controllers (`@GetMapping`, etc.)   |
| Spring Security      | `SecurityConfig.java`                   |
| JWT Authentication   | `JwtUtil`, `JwtAuthenticationFilter`    |
| JPA / Hibernate      | All model entities                      |
| Role-based Access    | `@PreAuthorize` in controllers          |
| DTO Pattern          | `dto/` package                          |
| Service Layer        | `service/` package                      |
| Swagger Docs         | `SwaggerConfig` + annotations           |
| Global Error Handling| `GlobalExceptionHandler.java`           |

---

## 🔐 Roles Summary

| Role    | Can Do                                                         |
|---------|----------------------------------------------------------------|
| ADMIN   | Full access — all CRUD on all resources                        |
| DOCTOR  | View/update own profile, view their appointments, update status|
| PATIENT | Book appointments, view own appointments, update own profile   |
