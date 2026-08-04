# Restful Booker API Framework

## Project Overview

This repository contains an API automation testing framework built for the Restful Booker API.

The project uses Rest Assured, TestNG, and Allure Report to automate REST API testing. It was created as part of my QA Automation learning journey to practice API testing, authentication, and CRUD operations.

---

## Key Features

- REST API automation testing
- Token authentication
- Create Booking
- Get Booking
- Update Booking
- Delete Booking
- TestNG test execution
- Allure reporting
- Maven project structure

---

## Technologies

| Technology | Purpose |
|------------|---------|
| Java | Programming Language |
| Rest Assured | API Test Automation |
| TestNG | Test Framework |
| Maven | Build and Dependency Management |
| Allure Report | Test Reporting |

---

## Tested API Endpoints

The project includes automated tests for:

- Authentication
- Create Booking
- Get Booking
- Update Booking
- Delete Booking

---

## Project Structure

```text
RestfulBookerAPIFramework
├── src
├── pom.xml
├── testng.xml
└── README.md
```

- **src** – API test classes
- **pom.xml** – Project dependencies
- **testng.xml** – TestNG configuration
- **README.md** – Project documentation

---

## Getting Started

### Clone the repository

```bash
git clone https://github.com/Ana-Narimanidze/RestfulBookerAPIFramework.git
```

### Install dependencies

```bash
mvn clean install
```

### Run the tests

```bash
mvn clean test
```

---

## Generate Allure Report

```bash
allure serve target/allure-results
```

---

## What I Practiced

During this project I practiced:

- Creating REST API automation tests
- Working with Rest Assured
- Using TestNG
- Working with API authentication
- Testing CRUD operations
- Generating Allure Reports
- Organizing an API automation project with Maven

---

## Author

**Ana Narimanidze**

GitHub:
https://github.com/Ana-Narimanidze
