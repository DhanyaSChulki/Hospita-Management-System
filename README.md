# CarePoint – Hospital Management System

## 1. Project Overview
CarePoint is a web-based Hospital Management System developed using Java and Spring Boot. It provides a simple interface to manage patient records, perform CRUD operations, and generate reports.

**Live Application:**  
https://hospital-management-system-app.up.railway.app/

## 2. Features
- Add new patient records.
- View and search patient details.
- Update existing patient information.
- Delete patient records with confirmation.
- Generate admission-date reports.
- Generate ailment-wise and doctor-wise reports.
- Dashboard displaying patient, doctor, and ailment summaries.
- Patient name validation using JavaScript.
- Age validation between 0 and 120.
- Gender selection using radio buttons.
- Ailment and doctor selection using dropdowns.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot 3.3.5 | Backend framework |
| Spring Data JPA | Database operations |
| H2 Database | Data storage |
| HTML | Web page structure |
| CSS | Styling |
| Bootstrap 5.3.3 | Responsive interface |
| JavaScript | Frontend functionality and validation |
| Maven | Dependency management |
| Railway | Cloud deployment |

## 4. Project Structure

```text
CarePoint_Hospital_Management_System/
│
├── database/
│   └── create_database.sql
│
├── src/main/java/com/hospital/
│   ├── controller/
│   ├── service/
│   │   └── impl/
│   ├── repository/
│   ├── entity/
│   ├── dto/
│   ├── exception/
│   └── HospitalManagementSystemApplication.java
│
├── src/main/resources/
│   ├── static/
│   │   ├── index.html
│   │   ├── css/style.css
│   │   └── js/app.js
│   └── application.properties
│
├── docs/
│   └── API_TESTING.md
│
├── pom.xml
├── Dockerfile
└── README.md
```

## 5. Installation and Setup

**Requirements:** Java 17, Eclipse or IntelliJ IDEA, and Maven.

1. Download and extract the project ZIP.
2. Open Eclipse.
3. Select **File → Import → Maven → Existing Maven Projects**.
4. Browse and select the `CarePoint_Hospital_Management_System` folder.
5. Wait for Maven dependencies to download.
6. Open `HospitalManagementSystemApplication.java`.
7. Right-click and select **Run As → Java Application**.
8. Open the application in your browser:

```text
http://localhost:8080/
```

## 6. Database Configuration

The project uses the H2 in-memory database.

**Configuration:**
- Database: H2
- JDBC URL: `jdbc:h2:mem:hospitaldb`
- Username: `sa`
- Password: Empty
- Table creation: Automatic using Spring Data JPA.

**H2 Console:**

```text
http://localhost:8080/h2-console
```

Use the JDBC URL and credentials mentioned above to access the database.

**Note:** H2 is an in-memory database. Patient records are cleared when the application stops or restarts.

## 7. REST API Endpoints

**Base URL:** `/api/v1/patients`

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/patients` | Get all patients |
| GET | `/api/v1/patients/{patientId}` | Get patient by ID |
| POST | `/api/v1/patients` | Add a patient |
| PUT | `/api/v1/patients/{patientId}` | Update patient details |
| DELETE | `/api/v1/patients/{patientId}` | Delete a patient |
| GET | `/api/v1/patients/reports/admissions?start=YYYY-MM-DD&end=YYYY-MM-DD` | Admission report |
| GET | `/api/v1/patients/reports/ailment?ailment=fever` | Ailment report |
| GET | `/api/v1/patients/reports/doctor?doctor=Dr.%20Mehta` | Doctor report |
| GET | `/api/v1/patients/reports/metrics/doctors` | Doctor-wise patient count |
| GET | `/api/v1/patients/reports/metrics/ailments` | Ailment-wise patient count |

## 8. Cloud Deployment

The application is deployed on **Railway**.

**Live Application:**  
https://hospital-management-system-app.up.railway.app/

The application can be accessed through a web browser without running it locally.

## 9. API Testing

REST API endpoints can be tested using Postman.

The project includes API testing examples in:

```text
docs/API_TESTING.md
```

## 10. Project Information

- **Project Name:** CarePoint – Hospital Management System
- **Developer:** Gowda Harshita Doddaswamy
- **USN:** 4AL24CS075
- **Department:** Computer Science and Engineering
- **College:** Alva's Institute of Engineering and Technology







<img width="959" height="489" alt="1" src="https://github.com/user-attachments/assets/9f6cc6b9-1f68-4bbb-a0ae-04b636f1205a" />
<img width="951" height="491" alt="2" src="https://github.com/user-attachments/assets/11dd7194-501f-4c63-83ab-57eaafb25b4d" />
<img width="956" height="462" alt="3" src="https://github.com/user-attachments/assets/1ea27677-2775-48dc-8329-c19c89d87554" />
<img width="951" height="493" alt="4" src="https://github.com/user-attachments/assets/17528a12-02fd-44d6-9774-68d61a9e2846" />
