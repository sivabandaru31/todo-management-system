# Todo Management System

A full-stack **Todo Management System** developed using **Java, Spring Boot, React.js, and MySQL**. This application allows users to securely register, log in, and manage their daily tasks through RESTful APIs.

## 🚀 Technologies Used

### Backend
- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- JWT (JSON Web Token)
- BCrypt Password Encryption
- MySQL
- Maven
- ModelMapper
- REST APIs

### Frontend
- React.js
- JavaScript
- HTML5
- CSS3
- Bootstrap
- Axios
- React Router DOM

### Tools
- IntelliJ IDEA
- Postman
- MySQL Workbench
- Git & GitHub

## ✨ Features

### 🔐 Authentication & Authorization
- User Registration
- User Login using Username or Email
- JWT-based Authentication
- Secure password encryption using BCrypt
- Role-Based Authorization (ROLE_ADMIN and ROLE_USER)
- Automatic ROLE_USER assignment during registration
- Protected REST API endpoints
- Secure API communication using JWT tokens

### 📝 Todo Management
- Create a new Todo
- Retrieve all Todos
- Retrieve Todo by ID
- Update existing Todo
- Delete Todo
- Mark Todo as Completed
- Mark Todo as Incomplete
- Entity and DTO mapping using ModelMapper
- Database integration using MySQL

## 🏗️ Project Architecture

```text
todo-management-system
│
├── backend
│   ├── src/main/java
│   │   └── com.siva.todo_management
│   │       ├── controller
│   │       ├── dto
│   │       ├── entity
│   │       ├── exception
│   │       ├── repository
│   │       ├── security
│   │       ├── service
│   │       │   └── impl
│   │       └── TodoManagementApplication.java
│   │
│   ├── src/main/resources
│   │   └── application.properties
│   └── pom.xml
│
└── frontend
    ├── public
    ├── src
    │   ├── Components
    │   ├── Services
    │   ├── App.jsx
    │   └── main.jsx
    └── package.json
```

## 🔐 JWT Authentication Workflow

1. User registers with their details.
2. Password is encrypted using BCrypt.
3. The application automatically assigns the `ROLE_USER` role to the registered user.
4. User logs in using username or email and password.
5. Spring Security authenticates the user.
6. JWT token is generated after successful login.
7. The frontend stores the JWT token.
8. Axios attaches the JWT token to protected API requests using the Authorization header.
9. Spring Security validates the JWT token and checks user authorities before allowing access to protected resources.

## ⚙️ Configuration

Configure your MySQL database in `application.properties`.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/todo_management
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**Note:** Configure your JWT secret and expiration settings according to your application's JWT configuration. Never upload real passwords or secret keys to GitHub.

## ▶️ How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/sivabandaru31/Todo-Management-System.git
```

### 2. Backend Setup

- Open the backend project in IntelliJ IDEA.
- Configure your MySQL database.
- Update database credentials.
- Run the Spring Boot application.

### 3. Frontend Setup

Open the frontend folder in the terminal and execute:

```bash
npm install
npm start
```

### 4. Access the Application

```text
Frontend: http://localhost:3000
Backend:  http://localhost:8081
```

Register a new user, log in, and start managing your Todos.

## 🔗 API Operations

| Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/auth/register` | Register User |
| POST | `/api/auth/login` | User Login |
| POST | `/api/todos` | Create Todo |
| GET | `/api/todos` | Get All Todos |
| GET | `/api/todos/{id}` | Get Todo By ID |
| PUT | `/api/todos/{id}` | Update Todo |
| DELETE | `/api/todos/{id}` | Delete Todo |
| PATCH | `/api/todos/{id}/complete` | Complete Todo |
| PATCH | `/api/todos/{id}/in-complete` | Mark Todo Incomplete |

## 🔒 Security

- Spring Security for application security.
- JWT for stateless authentication.
- BCrypt for password encryption.
- Role-based access control.
- Protected endpoints for authenticated users.

## 👨‍💻 Author

**Siva Krishna Bandaru**

GitHub: https://github.com/sivabandaru31



## 👨‍💻 Author

**Siva Bandaru**

GitHub: https://github.com/sivabandaru31

---

⭐ If you find this project useful, consider giving it a star!
