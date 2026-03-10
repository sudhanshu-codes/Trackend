# Trackend 📚

Trackend is a simple **student attendance tracking web application** that helps students monitor their subject-wise attendance and stay above the **75% attendance requirement**.

The application allows users to add subjects, mark classes as present or absent, and automatically calculates attendance percentage in real time.

---

## 🚀 Features

* Add and manage subjects
* Mark classes as **Present** or **Absent**
* Automatic **attendance percentage calculation**
* **75% warning system** for low attendance
* Live subject statistics
* Clean and responsive UI

---

## 🛠 Tech Stack

**Backend**

* Java
* Spring Boot
* Spring Data JPA

**Database**

* MySQL

**Frontend**

* HTML
* CSS
* JavaScript

---

## 📂 Project Structure

```
Trackend
│
├── src/main/java
│   └── com.sudhanshu.attendance_tracker
│       ├── AttendanceTrackerApplication.java
│       ├── Subject.java
│       ├── SubjectController.java
│       ├── SubjectRepository.java
│       └── SubjectService.java
│
├── src/main/resources
│   ├── application.properties
│   └── static/index.html
│
└── pom.xml
```

---

## ⚙️ How to Run the Project

1. Clone the repository

```
git clone https://github.com/YOUR_USERNAME/Trackend.git
```

2. Open the project in **IntelliJ / VS Code**

3. Configure your **MySQL database** in `application.properties`

4. Run the Spring Boot application

```
AttendanceTrackerApplication.java
```

5. Open in browser

```
http://localhost:8080
```
