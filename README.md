# Employee WorkTrack Automation Testing Framework

End-to-end automation testing project for **Employee WorkTrack**, a web-based employee work management application. This project automates both **Employee** and **Admin** workflows using **Selenium WebDriver**, **Java 21**, **TestNG**, and **Maven** to validate the application's core functionalities.

---

## Table of Contents

- [Project Overview](#project-overview)
- [Application Under Test](#application-under-test)
- [Automation Scope](#automation-scope)
- [Automation Environment](#automation-environment)
- [Automation Framework](#automation-framework)
- [Repository Structure](#repository-structure)
- [Automated Test Modules](#automated-test-modules)
- [Automation Workflow](#automation-workflow)
- [Validation & Assertions](#validation--assertions)
- [Download Verification](#download-verification)
- [Tools Used](#tools-used)
- [How to Execute the Tests](#how-to-execute-the-tests)
- [Author](#author)

---

## Project Overview

Employee WorkTrack Automation Testing Framework is an end-to-end automation testing project developed using **Java 21**, **Selenium WebDriver**, **TestNG**, and **Maven**.

The framework automates both **Employee** and **Admin** modules of the Employee WorkTrack web application and validates the application's business functionalities through assertions and file download verification.

The automation suite covers login, attendance management, leave management, salary, task management, feedback, profile updates, report downloads, and logout functionality.

---

## Application Under Test

| **Item** | **Details** |
|----------|-------------|
| Application | Employee WorkTrack |
| Type | Web Application |
| URL | https://employee-worktrack-5lmu.vercel.app/login |
| User Roles | Employee, Admin |
| Testing Type | Automation Testing |

---

## Automation Scope

### Employee Modules

- Login
- Overview
- Office Attendance
- Attendance
- Leave
- Salary
- Tasks
- Feedback
- Profile
- Logout

### Admin Modules

- Login
- Overview
- Employees
- Attendance
- Leave Approval
- Salary
- Tasks
- Feedback
- Profile
- Logout

---

## Automation Environment

| **Item** | **Details** |
|----------|-------------|
| Operating System | Windows 11 |
| IDE | Eclipse IDE |
| Browser | Microsoft Edge |
| Programming Language | Java 21 |
| Automation Tool | Selenium WebDriver |
| Test Framework | TestNG |
| Build Tool | Maven |

---

## Automation Framework

The automation framework is developed using:

- Selenium WebDriver
- TestNG
- Explicit Waits
- Assertions
- Java File API for Download Verification
- Maven Dependency Management

---

## Repository Structure

```text
EmployeeWorkTrack
│
├── src
│   ├── main
│   │   ├── java
│   │   └── resources
│   │
│   └── test
│       ├── java
│       │   └── work
│       │       ├── employeeflow.java
│       │       └── adminflow.java
│       │
│       └── resources
│
├── target
├── test-output
├── pom.xml
└── README.md
```

---

## Automated Test Modules

### Employee Flow

- Employee Login
- Dashboard Verification
- Overview
- Clock In
- Clock Out
- Attendance Report Download
- Leave Request
- Salary Verification
- Task Verification
- Feedback Submission
- Profile Update
- Logout

### Admin Flow

- Admin Login
- Dashboard Verification
- Employee Creation
- Attendance Report Export
- Leave Approval
- Salary Report Export
- Task Assignment
- Feedback Report Export
- Profile Update
- Logout

---

## Automation Workflow

### Employee

```text
Login
   ↓
Overview
   ↓
Clock In
   ↓
Clock Out
   ↓
Attendance
   ↓
Leave
   ↓
Salary
   ↓
Tasks
   ↓
Feedback
   ↓
Profile
   ↓
Logout
```

### Admin

```text
Login
   ↓
Overview
   ↓
Employees
   ↓
Attendance
   ↓
Leave Approval
   ↓
Salary
   ↓
Task Assignment
   ↓
Feedback
   ↓
Profile
   ↓
Logout
```

---

## Validation & Assertions

The framework validates:

- Login functionality
- Dashboard navigation
- URL verification
- Success popup messages
- Employee creation
- Leave approval
- Task assignment
- Feedback submission
- Profile update
- Report downloads
- Logout functionality

---

## Download Verification

The automation verifies successful downloads of:

- Monthly Attendance Excel Report
- Employee CSV Report
- Attendance CSV Report
- Salary CSV Report
- Task CSV Report
- Feedback CSV Report

using the Java File API.

Example:

```java
File file = new File("C:\\Users\\91934\\Downloads\\employees.csv");
Assert.assertTrue(file.exists());
```

---

## Tools Used

| **Purpose** | **Tool** |
|-------------|----------|
| Programming Language | Java 21 |
| Automation Tool | Selenium WebDriver |
| Test Framework | TestNG |
| Build Tool | Maven |
| IDE | Eclipse IDE |
| Browser | Microsoft Edge |

---

## How to Execute the Tests

1. Clone the repository.
2. Open the project in Eclipse IDE.
3. Update Maven dependencies.
4. Configure Microsoft Edge Driver.
5. Execute `employeeflow.java` and `adminflow.java` using TestNG.
6. View the execution reports in the `test-output` folder.

---

## Author

**Sudharsan V**
