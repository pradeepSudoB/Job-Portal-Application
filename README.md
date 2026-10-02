

```markdown
# Recruit.ed - Job Recruitment Application

Recruit.ed is a web-based Job Recruitment Application developed to simplify the recruitment process between job seekers and employers.

The application provides separate functionality for candidates and employers. Candidates can register, log in, view and search for jobs, manage their profiles, and apply for available jobs. Employers can register, log in, post jobs, update job information, and view candidate responses.

The project is built using Java, Spring Boot, Spring MVC, Spring Security, Spring Data JPA, Hibernate, MySQL, Apache Velocity, Bootstrap, and Maven.

---

## Project Overview

Recruit.ed provides a platform where candidates and employers can interact through a centralized job recruitment system.

The application mainly consists of two user roles:

- Candidate
- Employer

### Candidate

A candidate can:

- Register an account
- Log in to the application
- View available jobs
- Search for jobs
- View job details
- Apply for jobs
- View profile information
- Manage profile information
- Log out

### Employer

An employer can:

- Register an account
- Log in to the application
- Post new jobs
- View posted jobs
- Update job information
- View candidate responses
- Manage job postings
- Log out

---

# Features

## Candidate Features

### Candidate Registration

New candidates can create an account by providing their required information.

The registration information is stored in the MySQL database.

### Candidate Login

Registered candidates can log in using their credentials.

Spring Security is used to authenticate users.

### View Jobs

Candidates can view the jobs available in the system.

### Search Jobs

Candidates can search for suitable job opportunities.

### View Job Details

Candidates can view detailed information about a job before applying.

### Apply for Jobs

Candidates can apply for available job opportunities.

### Candidate Profile

Candidates can view their profile information such as:

- Name
- Email
- University
- GPA
- LinkedIn URL

### Logout

Candidates can securely log out from the application.

---

# Employer Features

## Employer Registration

Employers can create an account in the application.

## Employer Login

Registered employers can log in using their credentials.

## Post Jobs

Employers can create new job postings.

Job information can be entered through the job posting form.

## View Jobs

Employers can view jobs that have been posted.

## Update Jobs

Employers can update existing job information.

## View Candidate Responses

Employers can view responses received from candidates for posted jobs.

## Logout

Employers can log out securely from the application.

---

# Authentication and Authorization

The application uses Spring Security for authentication and authorization.

Spring Security manages:

- User authentication
- Login
- Login failure
- Authorization
- Role-based access
- Logout

The application has separate access permissions for candidates and employers.

Candidate URLs are protected using the candidate role.

Employer URLs are protected using the employer role.

For example:

```java
.antMatchers("/employer*.htm")
    .access("hasRole('employer')")
```

and:

```java
.antMatchers("/candidate*.htm")
    .access("hasRole('candidate')")
```

The application uses:

```java
.formLogin()
    .loginPage("/login")
    .failureUrl("/login?error=true")
    .successHandler(loginSuccessHandler)
    .permitAll();
```

This configuration provides the login page and handles authentication failures and successful login processing.

---

# Technologies Used

## Programming Language

- Java 8

## Backend Technologies

- Spring Framework
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate

## Frontend Technologies

- HTML
- CSS
- JavaScript
- Bootstrap
- Apache Velocity

## Database

- MySQL 8.0

## Build Tool

- Maven

## IDE

- Eclipse IDE

## Version Control

- Git
- GitHub

## Database Tool

- MySQL Workbench

---

# Technology Explanation

## Java

Java is used as the primary programming language for developing the backend of the application.

The controllers, entities, repositories, configuration classes, and business logic are implemented using Java.

---

## Spring Boot

Spring Boot is used to simplify the development and execution of the Spring application.

It provides application configuration, dependency management, embedded server support, and integration with other Spring technologies.

---

## Spring MVC

Spring MVC is used to handle HTTP requests and responses.

Controllers receive requests from the browser, process the request, communicate with the required application components, and return the appropriate response.

---

## Spring Security

Spring Security is used for authentication and authorization.

It protects application resources and provides role-based access to candidate and employer functionality.

---

## Spring Data JPA

Spring Data JPA is used to simplify database operations.

Repository interfaces are used to communicate with the database without requiring SQL queries for every operation.

Examples include:

- CandidateRepository
- CandidateApplicationRepository
- EmployerRepository
- JobRepository

---

## Hibernate

Hibernate is used as the ORM framework.

ORM stands for Object Relational Mapping.

Hibernate maps Java entity classes to relational database tables.

For example:

```text
Java Entity              Database Table

Candidate        --->    candidate

Employer         --->    employer

Job              --->    job

CandidateApplication
                 --->    candidate_application
```

---

## MySQL

MySQL is used as the relational database for storing application data.

The application uses the database:

```text
recruited1
```

---

## Apache Velocity

Apache Velocity is used for server-side HTML page rendering.

The application uses `.vm` files as templates.

The templates are located inside:

```text
src/main/resources/templates/
```

Examples include:

```text
login.vm
register.vm
candidate_profile.vm
candidate_search_jobs.vm
candidate_view_jobs.vm
employer_job_listing.vm
employer_post_job.vm
employer_update_job.vm
employer_view_responses.vm
error.vm
```

---

## Bootstrap

Bootstrap is used to create the user interface and provide responsive layouts.

The application uses Bootstrap components such as:

- Navigation bars
- Buttons
- Forms
- Containers
- Grid layouts
- Tables

---

## Maven

Maven is used as the build and dependency management tool.

The project dependencies are defined in:

```text
pom.xml
```

Maven downloads and manages the required libraries for the application.

---

# Application Architecture

The application follows a layered architecture.

```text
+--------------------------------------------------+
|                    Browser                       |
|              HTML / CSS / JavaScript             |
|                 Velocity Pages                  |
+--------------------------+-----------------------+
                           |
                           v
+--------------------------------------------------+
|                Spring Security                  |
|          Authentication / Authorization         |
+--------------------------+-----------------------+
                           |
                           v
+--------------------------------------------------+
|                 Spring MVC                      |
|                 Controllers                     |
+--------------------------+-----------------------+
                           |
                           v
+--------------------------------------------------+
|               Repository Layer                  |
|               Spring Data JPA                   |
+--------------------------+-----------------------+
                           |
                           v
+--------------------------------------------------+
|                   Hibernate                     |
|                  ORM Layer                      |
+--------------------------+-----------------------+
                           |
                           v
+--------------------------------------------------+
|                    MySQL                        |
|                  recruited1                     |
+--------------------------------------------------+
```

---

# Application Request Flow

A typical request flows through the application in the following way:

```text
User
 |
 v
Browser
 |
 v
Spring Security
 |
 v
Controller
 |
 v
Repository
 |
 v
Spring Data JPA
 |
 v
Hibernate
 |
 v
MySQL
```

The response is then returned to the browser:

```text
MySQL
 |
 v
Hibernate
 |
 v
Spring Data JPA
 |
 v
Controller
 |
 v
Velocity Template
 |
 v
Browser
```

---

# Project Structure

```text
Recruit.ed
│
├── src
│   │
│   ├── main
│   │   │
│   │   ├── java
│   │   │   │
│   │   │   └── com.example
│   │   │       │
│   │   │       ├── controller
│   │   │       │
│   │   │       ├── entity
│   │   │       │
│   │   │       ├── repository
│   │   │       │
│   │   │       ├── request
│   │   │       │
│   │   │       └── util
│   │   │
│   │   └── resources
│   │       │
│   │       ├── templates
│   │       │   ├── login.vm
│   │       │   ├── register.vm
│   │       │   ├── candidate_profile.vm
│   │       │   ├── candidate_search_jobs.vm
│   │       │   ├── candidate_view_jobs.vm
│   │       │   ├── employer_job_listing.vm
│   │       │   ├── employer_post_job.vm
│   │       │   ├── employer_update_job.vm
│   │       │   ├── employer_view_responses.vm
│   │       │   └── error.vm
│   │       │
│   │       └── application.properties
│   │
│   └── test
│
├── pom.xml
└── README.md
```

---

# Database

The application uses MySQL as the database.

## Database Name

```text
recruited1
```

## Database URL

```text
jdbc:mysql://localhost:3306/recruited1
```

## Database Username

The local MySQL configuration uses:

```text
root
```

The password should be configured locally and should not be committed to GitHub.

---

# Database Configuration

The database configuration is stored in:

```text
src/main/resources/application.properties
```

The important properties are:

```properties
server.port=8081

spring.datasource.url=jdbc:mysql://localhost:3306/recruited1
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update
```

Replace:

```text
YOUR_MYSQL_PASSWORD
```

with the password configured for the local MySQL installation.

Do not commit the real password to GitHub.

---

# Hibernate Database Configuration

The application uses:

```properties
spring.jpa.hibernate.ddl-auto=update
```

This allows Hibernate to automatically create or update the database schema based on the application's entity classes.

When the application starts, Hibernate checks the database and updates the required tables.

---

# Main Application Port

The application runs on:

```text
8081
```

The application can be accessed through:

```text
http://localhost:8081
```

The server configuration is:

```properties
server.port=${port:8081}
```

---

# Installation and Setup

## Prerequisites

Install the following software:

1. Java JDK 8
2. Eclipse IDE
3. Maven
4. MySQL Server
5. MySQL Workbench
6. Git

---

# Step 1 - Clone the Repository

Clone the project from GitHub:

```bash
git clone <repository-url>
```

Move into the project directory:

```bash
cd Recruit.ed
```

---

# Step 2 - Create the Database

Open MySQL Workbench.

Create the database:

```sql
CREATE DATABASE recruited1;
```

Verify the database:

```sql
SHOW DATABASES;
```

The database should contain:

```text
recruited1
```

---

# Step 3 - Configure Database Credentials

Open:

```text
src/main/resources/application.properties
```

Configure:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/recruited1
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

Replace the password with your local MySQL password.

---

# Step 4 - Open the Project in Eclipse

Open Eclipse.

Select:

```text
File
```

Then:

```text
Import
```

Select:

```text
Maven
```

Then:

```text
Existing Maven Projects
```

Select the project folder.

Click:

```text
Finish
```

---

# Step 5 - Update Maven Dependencies

Right-click the project.

Select:

```text
Maven
    -> Update Project
```

Select the project and click:

```text
OK
```

Wait until Maven finishes downloading the dependencies.

---

# Step 6 - Run the Application

Find the main Spring Boot class:

```text
SpringDataDemoApplication.java
```

Right-click the file.

Select:

```text
Run As
    -> Java Application
```

Wait until the application starts successfully.

---

# Step 7 - Open the Application

Open a browser and visit:

```text
http://localhost:8081
```

The application login page should appear.

---

# User Workflows

## Candidate Workflow

```text
Registration
     |
     v
Login
     |
     v
Candidate Dashboard
     |
     v
View / Search Jobs
     |
     v
View Job Details
     |
     v
Apply for Job
     |
     v
View Profile
     |
     v
Logout
```

---

## Employer Workflow

```text
Registration
     |
     v
Login
     |
     v
Employer Dashboard
     |
     v
Post Job
     |
     v
View Jobs
     |
     v
Update Job
     |
     v
View Candidate Responses
     |
     v
Logout
```

---

# Candidate Module

The candidate module provides functionality for job seekers.

Candidates can:

- Create an account
- Log in
- View jobs
- Search jobs
- View job details
- Apply for jobs
- View their profile
- View candidate information
- Log out

---

# Employer Module

The employer module provides functionality for recruiters.

Employers can:

- Create an account
- Log in
- Post jobs
- View jobs
- Update jobs
- View candidate responses
- Log out

---

# Profile Management

The candidate profile page displays candidate information.

The profile includes information such as:

```text
Name
LinkedIn URL
University Name
GPA
Email Address
```

The information is populated using the candidate object.

Example Velocity expression:

```html
<h3>Name : $candidate.Name</h3>
```

This allows the page to display the candidate's information dynamically.

---

# Login and Logout

The application uses Spring Security for authentication.

The login page is:

```text
/login
```

The logout endpoint is:

```text
/logout.htm
```

The logout controller clears the Spring Security authentication context and redirects the user back toward the login page.

---

# Repository Layer

The repository layer is responsible for database access.

The application contains repositories for the main application entities.

Examples:

```text
CandidateRepository
CandidateApplicationRepository
EmployerRepository
JobRepository
```

Spring Data JPA provides database operations through these repositories.

---

# Entity Layer

The entity layer contains Java classes representing application data.

The project contains entities related to:

- Candidates
- Employers
- Jobs
- Candidate applications
- Users

Hibernate maps these Java entities to MySQL tables.

---

# Controller Layer

The controller layer handles requests from the browser.

The project contains controllers for areas such as:

- Login
- Logout
- Registration
- Candidate job activities
- Employer job listing
- Employer job posting
- Employer job updating
- Employer candidate responses

Controllers communicate with the appropriate application components and return the required pages.

---

# Velocity Templates

The application uses Apache Velocity for server-side rendering.

The templates are located at:

```text
src/main/resources/templates/
```

The main templates include:

```text
login.vm
register.vm
candidate_profile.vm
candidate_search_jobs.vm
candidate_view_jobs.vm
employer_job_listing.vm
employer_post_job.vm
employer_update_job.vm
employer_view_responses.vm
error.vm
```

Velocity expressions are used to display dynamic data.

Example:

```html
<h3>Name : $candidate.Name</h3>
```

---

# Configuration

The application uses the following important configuration:

```properties
server.port=8081

spring.datasource.url=jdbc:mysql://localhost:3306/recruited1

spring.datasource.username=root

spring.jpa.show-sql=true

spring.jpa.hibernate.ddl-auto=update
```

The project also contains Velocity configuration for server-side templates.

---

# Testing the Application

After starting the application, the following functionality can be tested.

## Candidate Testing

1. Open the application.
2. Register a candidate.
3. Log in as the candidate.
4. Open the jobs page.
5. Search for jobs.
6. View job details.
7. Apply for a job.
8. Open the candidate profile.
9. Log out.

## Employer Testing

1. Register an employer.
2. Log in as the employer.
3. Open the employer dashboard.
4. Create a job.
5. View the posted job.
6. Update the job.
7. View candidate responses.
8. Log out.

---

# MySQL Verification

The database can be checked using MySQL Workbench.

Select the database:

```sql
USE recruited1;
```

View the tables:

```sql
SHOW TABLES;
```

The tables are created and updated by Hibernate based on the project's entity classes.

---

# Troubleshooting

## MySQL Communications Link Failure

If the application shows a MySQL connection error, check:

- MySQL Server is running
- Database name is correct
- MySQL username is correct
- MySQL password is correct
- MySQL is running on port 3306

---

## Database Does Not Exist

Create the database:

```sql
CREATE DATABASE recruited1;
```

Then restart the application.

---

## Tables Are Not Created

Check:

```properties
spring.jpa.hibernate.ddl-auto=update
```

Then restart the application.

---

## Port 8081 Is Already in Use

Change:

```properties
server.port=8081
```

to:

```properties
server.port=8082
```

Then open:

```text
http://localhost:8082
```

---

## Maven Dependency Problems

In Eclipse:

```text
Right Click Project
        |
        v
Maven
        |
        v
Update Project
```

Then clean and rebuild the project if required.

---

# Important Security Note

Never upload sensitive information to GitHub.

Do not commit:

```text
MySQL passwords
API keys
Access tokens
Private keys
Personal credentials
```

For local development, configure the actual database password in your local `application.properties`.

For a public GitHub repository, use environment variables or an external configuration mechanism for sensitive information.

---

# Future Enhancements

The application can be improved by adding:

- Password encryption improvements
- Resume upload
- Email notifications
- Advanced job search
- Job filtering
- Pagination
- Candidate dashboard
- Employer dashboard
- Application status tracking
- REST APIs
- React frontend
- Improved validation
- Unit testing
- Integration testing
- Docker support
- Cloud deployment
- Admin dashboard
- Improved UI/UX

---

# Learning Outcomes

This project provides practical experience in:

- Java
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- HTML
- CSS
- Bootstrap
- JavaScript
- Apache Velocity
- Maven
- Git
- GitHub
- MVC architecture
- Authentication
- Authorization
- Role-based access control
- CRUD operations
- Database integration
- Server-side rendering

---

# Project Highlights

- Web-based job recruitment platform
- Candidate and employer modules
- Candidate registration and login
- Employer registration and login
- Job posting
- Job searching
- Job applications
- Candidate profile management
- Employer job management
- Candidate response management
- Spring Security authentication
- Role-based authorization
- Spring Data JPA integration
- Hibernate ORM
- MySQL database
- Maven project
- Velocity-based server-side rendering
- Bootstrap-based UI

---

# Project Purpose

The main purpose of this project is to demonstrate the development of a Java-based web application using Spring technologies and relational database integration.

The project provides practical implementation of:

```text
Java
   |
Spring Boot
   |
Spring MVC
   |
Spring Security
   |
Spring Data JPA
   |
Hibernate
   |
MySQL
```

It also demonstrates how frontend pages communicate with backend controllers and how backend components interact with a relational database.

---

# Author

## B Pradeep

Java Full Stack Developer

### Skills Used in the Project

- Java
- Spring
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- HTML
- CSS
- Bootstrap
- JavaScript
- Maven
- Git
- GitHub

---

# License

This project is developed for educational, learning, and portfolio purposes.
```

This is the **actual README content**, not a README outline. You can paste the entire block into `README.md` and push it to your repository.