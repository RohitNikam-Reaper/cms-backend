markdown# 🎓 Course Management System

A full-stack web application for managing courses, students, and enrollments.

## 🛠️ Tech Stack

**Backend**
- Java 17
- Spring Boot 3.5.1
- Spring Data JPA
- MySQL
- Maven
- Lombok

**Frontend**
- React (Vite)
- Bootstrap 5
- Axios
- React Router DOM

## ✨ Features

- 📚 Add, edit, delete and search courses
- 🎓 Add, edit and delete students
- 📋 Enroll students into courses
- ⚡ Real-time enrollment capacity tracking
- ✅ Email validation and form validation
- 🚫 Prevents duplicate enrollments
- 🚫 Prevents enrolling into full courses

## 🚀 Getting Started

### Prerequisites
- Java 17
- MySQL
- Node.js
- Maven

### Backend Setup

1. Clone the repository
```bash
   git clone https://github.com/NightReaper07/cms-backend.git
```

2. Create MySQL database
```sql
   CREATE DATABASE course_management;
   CREATE USER 'cmsuser'@'localhost' IDENTIFIED BY 'cmspassword';
   GRANT ALL PRIVILEGES ON course_management.* TO 'cmsuser'@'localhost';
```

3. Update `src/main/resources/application.properties`
```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/course_management
   spring.datasource.username=cmsuser
   spring.datasource.password=cmspassword
```

4. Run the backend
```bash
   ./mvnw spring-boot:run
```
Backend runs on `http://localhost:8080`

### Frontend Setup

1. Clone the frontend repository
```bash
   git clone https://github.com/NightReaper07/cms-frontend.git
```

2. Install dependencies
```bash
   cd cms-frontend
   npm install
   npm install axios react-router-dom
   npm install bootstrap
```

3. Run the frontend
```bash
   npm run dev
```
Frontend runs on `http://localhost:5173`

## 📡 API Endpoints

### Courses
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/courses` | Get all courses |
| GET | `/api/courses/{id}` | Get course by ID |
| POST | `/api/courses` | Create a course |
| PUT | `/api/courses/{id}` | Update a course |
| DELETE | `/api/courses/{id}` | Delete a course |
| POST | `/api/courses/enroll` | Enroll a student |
| DELETE | `/api/courses/enrollment/{id}` | Drop enrollment |

### Students
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| POST | `/api/students` | Create a student |
| PUT | `/api/students/{id}` | Update a student |
| DELETE | `/api/students/{id}` | Delete a student |

## 📁 Project Structure
cms-backend/
├── src/main/java/com/cms/backend/
│   ├── config/
│   │   └── CorsConfig.java
│   ├── controller/
│   │   ├── CourseController.java
│   │   └── StudentController.java
│   ├── model/
│   │   ├── Course.java
│   │   ├── Student.java
│   │   └── Enrollment.java
│   ├── repository/
│   │   ├── CourseRepository.java
│   │   ├── StudentRepository.java
│   │   └── EnrollmentRepository.java
│   ├── service/
│   │   ├── CourseService.java
│   │   └── StudentService.java
│   └── BackendApplication.java
└── src/main/resources/
└── application.properties

## 👨‍💻 Author
Made with ❤️ using Spring Boot and React
After pasting, commit and push it:

Git → Commit → type add README → Commit and Push → Push

Then do the same for your frontend repo — want me to give you a README for that too?just give me one thing i can copy fully10:28 PMHere's one complete README that covers both frontend and backend together. Put this in both repos:
markdown# 🎓 Course Management System

A full-stack web application for managing courses, students, and enrollments — built with Spring Boot and React.

## 🛠️ Tech Stack

| Frontend | Backend | Database |
|----------|---------|----------|
| React + Vite | Spring Boot 3.5.1 | MySQL |
| Bootstrap 5 | Spring Data JPA | |
| Axios | Java 17 | |
| React Router | Maven + Lombok | |

## ✨ Features

- 📚 Add, edit, delete and search courses
- 🎓 Add, edit and delete students
- 📋 Enroll students into courses
- ⚡ Real-time enrollment capacity tracking
- ✅ Email and form validation
- 🚫 Prevents duplicate enrollments
- 🚫 Prevents enrolling into full courses

## 🚀 How to Run Locally

### 1. Database Setup (MySQL)
```sql
CREATE DATABASE course_management;
CREATE USER 'cmsuser'@'localhost' IDENTIFIED BY 'cmspassword';
GRANT ALL PRIVILEGES ON course_management.* TO 'cmsuser'@'localhost';
FLUSH PRIVILEGES;
```

### 2. Backend Setup
```bash
git clone https://github.com/NightReaper07/cms-backend.git
cd cms-backend
./mvnw spring-boot:run
```
Runs on → http://localhost:8080

### 3. Frontend Setup
```bash
git clone https://github.com/NightReaper07/cms-frontend.git
cd cms-frontend
npm install
npm install axios react-router-dom bootstrap
npm run dev
```
Runs on → http://localhost:5173

## 📡 API Endpoints

### Courses
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/courses` | Get all courses |
| GET | `/api/courses?search=java` | Search courses |
| GET | `/api/courses/{id}` | Get one course |
| POST | `/api/courses` | Create course |
| PUT | `/api/courses/{id}` | Update course |
| DELETE | `/api/courses/{id}` | Delete course |
| POST | `/api/courses/enroll` | Enroll student |
| DELETE | `/api/courses/enrollment/{id}` | Drop enrollment |

### Students
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get one student |
| POST | `/api/students` | Create student |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

## 📁 Project Structure
cms-backend/
├── src/main/java/com/cms/backend/
│   ├── config/          → CorsConfig.java
│   ├── controller/      → CourseController, StudentController
│   ├── model/           → Course, Student, Enrollment
│   ├── repository/      → JPA Repositories
│   ├── service/         → CourseService, StudentService
│   └── BackendApplication.java
└── src/main/resources/
└── application.properties
cms-frontend/
├── src/
│   ├── api/             → api.js
│   ├── pages/           → CoursesPage, StudentsPage, EnrollmentsPage
│   ├── App.jsx
│   └── main.jsx
└── index.html

## 👨‍💻 Author
Made with ❤️ using Spring Boot and React