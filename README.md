# 🐾 Furora – A New Beginning for Every Pet

**Furora** is an online pet adoption platform designed to connect pets in need of loving homes with people who want to adopt them. It provides a digital platform to make the pet adoption process easier, more accessible, and organized.

🌐 **Live Website:** https://furora-gjvg.onrender.com

💻 **GitHub Repository:** https://github.com/svedanshi18-maker/Furora

---

## 📌 Project Overview

Furora aims to encourage responsible pet adoption by providing a platform where users can explore adoption opportunities and interact through different roles.

The platform is designed around three main user roles:

- **Admin:** Manages and oversees platform activities.
- **Shelter:** Represents shelters and manages pet-related adoption information.
- **Adopter:** Allows users to explore pets and participate in the adoption process.

## ✨ Key Features

- Online pet adoption platform.
- User registration and login.
- Role-based access for Admin, Shelter, and Adopter.
- Database-backed application using MySQL.
- Java Servlet-based backend.
- Web-based user interface.
- Cloud deployment for online accessibility.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Java Servlets | Server-side application logic |
| JDBC | Database connectivity |
| MySQL / TiDB Cloud | Database management |
| HTML | Webpage structure |
| CSS | Styling and layout |
| Apache Tomcat 10.1 | Application server |
| Maven | Project build management |
| Docker | Containerization |
| Render | Application deployment |
| GitHub | Version control and source code |

## 🏗️ Project Structure

```text
Furora/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/furora/
│       │       ├── dao/
│       │       ├── model/
│       │       ├── servlet/
│       │       └── util/
│       │
│       └── webapp/
│
├── target/
├── Dockerfile
├── pom.xml
└── .gitignore
```

### Folder Description

- `dao/` – Database access operations.
- `model/` – Java model classes.
- `servlet/` – Handles HTTP requests and application logic.
- `util/` – Utility classes, including database connectivity.
- `webapp/` – Web application resources and frontend files.
- `pom.xml` – Maven dependencies and build configuration.
- `Dockerfile` – Instructions for building the application container.

## ⚙️ Installation and Setup

### Prerequisites

Make sure you have:

- Java JDK 21
- Apache Maven
- MySQL-compatible database
- Apache Tomcat 10.1 (if running without Docker)
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/svedanshi18-maker/Furora.git
```

### 2. Open the Project

```bash
cd Furora
```

Open the project in IntelliJ IDEA or another Java IDE.

### 3. Configure Database

Create a database named:

```sql
CREATE DATABASE furora;
```

Import the project's database backup or execute the required SQL schema.

Configure the following environment variables for database connectivity:

| Variable | Description |
|---|---|
| `MYSQLHOST` | Database host |
| `MYSQLPORT` | Database port |
| `MYSQLDATABASE` | Database name |
| `MYSQLUSER` | Database username |
| `MYSQLPASSWORD` | Database password |

The application uses JDBC to connect to the MySQL-compatible database.

**Note:** The current cloud database configuration uses TLS certificate verification. Configure a compatible secure database connection when running locally.

### 4. Build the Project

Run:

```bash
mvn clean package
```

This builds the application WAR file in the `target` directory.

### 5. Run the Application

Deploy the generated WAR file to Apache Tomcat 10.1, or build and run the Docker image using the included Dockerfile.

## ☁️ Deployment

Furora is deployed using:

- **Application Hosting:** Render
- **Database Hosting:** TiDB Cloud Starter
- **Database Management:** MySQL Workbench
- **Source Code Hosting:** GitHub

The application connects to the cloud database through environment variables configured in Render.

## 🎯 Project Objective

The main objective of Furora is to promote pet adoption and provide a convenient digital platform connecting shelters and potential adopters.

It aims to make finding a loving home for pets simpler and more accessible.

## 🚀 Future Enhancements

- Pet image galleries and advanced search filters.
- Adoption application tracking.
- Online communication between shelters and adopters.
- Adoption status notifications.
- Enhanced dashboard analytics.

## 👩‍💻 Project Information

**Project Name:** Furora  
**Tagline:** A New Beginning for Every Pet  
**Domain:** Web Development / Pet Adoption  
**Backend:** Java  
**Database:** MySQL-compatible TiDB Cloud  

---

**Furora – Because every pet deserves a loving home. 🐶🐱**
