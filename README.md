# 🎓 Student Attendance Analytics API

A backend-focused attendance system built using Spring Boot in Java, integrated with MySQL and Spring Data JPA for automated schema creation and attendance analytics.

# ⚙️ Tech Stack
* Java

* Spring Boot

* Spring Data JPA

* MySQL

* Maven

* REST API

# 🚀 Features

* ✅ Mark attendance: PRESENT, ABSENT, LATE

* 📊 Calculate attendance percentage

* 📅 Generate monthly attendance summary (by month & year)

* 📈 Fetch attendance trends ordered by date

* 🛠 JPA auto-schema and table generation

* 📤 JSON-based aggregated analytics response

# 🏛 Architecture

      Controller Layer  →  Service Layer  →  Repository Layer  →  Database


* Controllers handle routing & responses

* Service layer contains all business & analytics logic

* Repository interacts with MySQL using JPA ORM

* DB table is automatically created by JPA (Hibernate DDL)

# 📌 API Endpoints

| Function              | Method | Endpoint                                               |
| --------------------- | ------ | ------------------------------------------------------ |
| Mark Attendance       | `POST` | `/attendance/mark`                                     |
| Attendance Percentage | `GET`  | `/attendance/{rollNo}/percentage`                      |
| Monthly Report        | `GET`  | `/attendance/report/month/{rollNo}?month={m}&year={y}` |
| Trend Insights        | `GET`  | `/attendance/trends/{rollNo}`                          |

# 📬 Sample Request — Mark Attendance

     {
      "rollNo": 11,
      "studentName": "Anushri",
      "status": "PRESENT",
      "date": "2025-11-05"
     }

# 📤 Sample Response

    {
      "id": 1,
      "rollNo": 11,
      "studentName": "Anushri",
      "status": "PRESENT",
      "date": "2025-11-05"
    }
# 🛢 Database Details

* Database Name: attendance_db

* JPA automatically generates table: attendance

* Key fields: id, rollNo, studentName, status, date

To verify stored records in MySQL Workbench:

    USE attendance_db;
    SELECT * FROM attendance;

# 📊 Example Analytics Output

* ✅ Attendance Percentage API:
  
        { "rollNo": 11, "percentage": 83.33 }

* ✅ Monthly Summary API:

      { "rollNo": 11, "month": 11, "year": 2025, "present": 8, "absent": 3, "late": 1 }

* ✅ Trend API:

      [
        { "date": "2025-10-26", "status": "PRESENT" },
        { "date": "2025-11-01", "status": "PRESENT" }
      ]

# 📂 How to Run This Project

1. Clone the repository

2. Configure MySQL credentials inside application.properties

3. Run the project

       mvn spring-boot:run


4. Test APIs using Postman or browser.
  
# ✨ Why This Project?

* Showcases backend analytics instead of repeated CRUD UI

* Demonstrates good architecture, JPA ORM, MySQL integration, RESTful JSON reporting

* Provides technical variety in resume & GitHub profile




