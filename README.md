# ⏱️ Employee Attendance Tracker REST API

<div align="center">

<img src="https://readme-typing-svg.demolab.com?font=JetBrains+Mono&weight=600&size=26&duration=3000&pause=1000&color=20C9A6&center=true&vCenter=true&width=850&lines=Employee+Attendance+Tracker;Track+Attendance+Records;Built+with+Java+%26+Spring+Boot" alt="Animated project title" />

<br/>

**A backend REST API for managing employee attendance records using Java and Spring Boot.**

<br/>

<img src="https://img.shields.io/badge/Java-Spring%20Boot-102A43?style=for-the-badge&logo=springboot&logoColor=white" />
<img src="https://img.shields.io/badge/API-REST-087F8C?style=for-the-badge&logo=fastapi&logoColor=white" />
<img src="https://img.shields.io/badge/Domain-Workforce%20Management-20C9A6?style=for-the-badge" />

<br/><br/>

<img src="https://img.shields.io/badge/Project-07-20C9A6?style=flat-square" />
<img src="https://img.shields.io/badge/Operations-CRUD-087F8C?style=flat-square" />
<img src="https://img.shields.io/badge/Backend-REST%20API-102A43?style=flat-square" />

</div>

---

## 🏢 About the Project

The **Employee Attendance Tracker REST API** is a backend application designed to manage employee attendance records.

It provides REST endpoints to mark attendance, retrieve attendance records, find an individual record, update attendance information, and delete records.

The application follows a controller-service approach, separating HTTP request handling from attendance-related service operations.

## ✨ Implemented Features

| Feature | Description |
|---|---|
| 🟢 Mark Attendance | Create an attendance record |
| 📋 View Attendance | Retrieve all attendance records |
| 🔍 Find Attendance | Retrieve a record using its ID |
| ✏️ Update Attendance | Modify an existing attendance record |
| 🗑️ Delete Attendance | Delete a record using its ID |

## 🧰 Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application development |
| Spring Web | REST API development |
| Spring Framework | Dependency injection and service components |

*Database and persistence technologies should be added after confirming the project's entity, repository, and configuration files.*

## 🏛️ Application Architecture

The controller receives HTTP requests and delegates attendance operations to the service layer.

```mermaid id="att092"
flowchart TD
    A["🌐 Client / Postman"] --> B["⏱️ EmployeeAttendanceController"]
    B --> C["⚙️ AttendanceService"]
    C --> D["Attendance Operations"]
    D --> C
    C --> B
    B --> A

    style A fill:#102A43,color:#fff
    style B fill:#087F8C,color:#fff
    style C fill:#20C9A6,color:#102A43
    style D fill:#235B65,color:#fff
```

## 📁 Project Structure

The following structure is based on the controller's package and class references. The repository and entity implementation details can be added once confirmed.

```text id="atp301"
employee-attendance-tracker/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/msn/employee_attendance_tracker/
│       │       │
│       │       ├── controller/
│       │       │   └── EmployeeAttendanceController.java
│       │       │
│       │       ├── service/
│       │       │   └── AttendanceService.java
│       │       │
│       │       └── entity/
│       │           └── AttendanceEntity.java
│       │
│       └── resources/
│           └── application.properties
│
└── README.md
```

## 🔗 REST API Endpoints

**Base URL:** `http://localhost:8431/attendance`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/attendance` | Mark employee attendance |
| GET | `/attendance` | Retrieve all attendance records |
| GET | `/attendance/getAttendanceById/{id}` | Retrieve attendance by ID |
| PUT | `/attendance/updateAttendanceById/{id}` | Update attendance record |
| DELETE | `/attendance/deleteAttendanceById/{id}` | Delete attendance record |

## 📬 API Testing with Postman

### 1. Mark Attendance

**POST** `/attendance`

Send a JSON request body matching the fields in `AttendanceEntity`.

```json
{
  "replaceWith": "Actual AttendanceEntity fields"
}
```

*Replace this illustrative payload with the actual entity fields before testing.*

### 2. Get All Attendance Records

**GET** `/attendance`

Retrieves the attendance records returned by the service.

### 3. Get Attendance by ID

**GET** `/attendance/getAttendanceById/1`

Retrieves the attendance record associated with the specified ID.

### 4. Update Attendance

**PUT** `/attendance/updateAttendanceById/1`

Send the updated attendance information as a JSON request body matching `AttendanceEntity`.

### 5. Delete Attendance

**DELETE** `/attendance/deleteAttendanceById/1`

Example response:

```text
Employee Attendance with Id 1 has Deleted
```

## ⚙️ Getting Started

### Prerequisites

- Java JDK
- IntelliJ IDEA or another Java IDE
- Postman for API testing
- The database configured by the project, if applicable

### 1. Clone the Repository

```bash
git clone https://github.com/seshadrinaidu/employee-attendance-tracker.git
```

### 2. Navigate to the Project

```bash
cd employee-attendance-tracker
```

### 3. Configure the Application

The controller documents port `8431`.

If the port is not already configured, add this to `application.properties`:

```properties
server.port=8431
```

Configure the database connection using the actual database settings in your project.

### 4. Run the Application

Run the main Spring Boot application class from your IDE, or use the build tool configured in the project.

### 5. Test the API

Open Postman and use:

```text
http://localhost:8431/attendance
```

## 🧠 Concepts Practiced

- Building RESTful APIs using Spring Boot.
- Implementing CRUD operations.
- Handling HTTP methods and path variables.
- Separating controller and service responsibilities.
- Working with entity-based request and response objects.
- Testing backend endpoints using Postman.

## 🚀 Potential Future Enhancements

These are possible extensions, not features confirmed in the current implementation:

- Track employee check-in and check-out times.
- Support attendance statuses such as PRESENT, ABSENT, and HALF_DAY.
- Prevent duplicate attendance entries for the same employee and date.
- Calculate daily and monthly attendance summaries.
- Add employee-wise attendance search.
- Introduce pagination and sorting.
- Add request validation and centralized exception handling.
- Implement authentication and role-based access for employees and administrators.

## 👨‍💻 Author

<div align="center">

### Seshadri Naidu

**Java Backend Developer | MCA Graduate**

Building practical backend applications using Java and Spring Boot.

<br/>

<a href="https://github.com/seshadrinaidu">
  <img src="https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white" />
</a>
<a href="https://www.linkedin.com/in/seshadrinaidu/">
  <img src="https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white" />
</a>

<br/><br/>

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:102A43,45:087F8C,100:20C9A6&height=130&section=footer&text=Every%20Minute%20Counts&fontColor=FFFFFF&fontSize=24&animation=fadeIn" width="100%" />

**Built with Java, Spring Boot, and consistency.**

</div>
