# Selenium E2E Test Framework — OrangeHRM

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.27.0-43B02A?style=for-the-badge&logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7.9.0-FF6C37?style=for-the-badge&logo=testng&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9.14-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Status](https://img.shields.io/badge/Tests-8%20passing-brightgreen?style=for-the-badge)

Framework de automatización de pruebas web con Selenium 4 + Java + TestNG.
Implementa Page Object Model (POM), WebDriverWait para sincronización y
WebDriverManager para gestión automática del driver. Cubre los módulos de
Login y gestión de empleados de OrangeHRM Demo.

---

## Tech stack

| Tool | Purpose |
|---|---|
| Selenium 4 | Web automation framework |
| Java 21 | Programming language |
| TestNG | Test runner and assertions |
| Maven | Dependency management and build |
| WebDriverManager | Automatic driver management |
| Page Object Model | Test architecture pattern |

---

## Project structure

selenium-orangeHRM/
├── src/
│   └── test/
│       ├── java/com/orangehrm/
│       │   ├── pages/
│       │   │   ├── LoginPage.java
│       │   │   ├── DashboardPage.java
│       │   │   └── EmployeePage.java
│       │   ├── tests/
│       │   │   ├── BaseTest.java
│       │   │   ├── LoginTest.java
│       │   │   └── EmployeeTest.java
│       │   └── utils/
│       │       └── ConfigReader.java
│       └── resources/
│           ├── config.properties
│           └── testng.xml
└── pom.xml

---

## Test coverage

| Suite | Tests | Coverage |
|---|---|---|
| Login | 4 | Valid login, invalid password, invalid username, empty fields |
| Employee | 4 | Navigate to list, list has records, navigate to add, add new employee |
| **Total** | **8** | |

---

## Getting started

### Prerequisites
- Java JDK 21+
- Maven 3.9+
- Google Chrome (latest)

### Installation
```bash
# Clone the repository
git clone https://github.com/CarobethPaez/selenium-orangeHRM.git
cd selenium-orangeHRM

# Install dependencies
mvn dependency:resolve
```

### Run tests
```bash
# Run full suite
mvn test

# Run specific test class
mvn test -Dtest=LoginTest

# Run specific test method
mvn test -Dtest=LoginTest#testValidLogin
```

---

## Key design decisions

**WebDriverWait over implicit waits** — explicit waits are used for every
element interaction to avoid flaky tests caused by dynamic content loading.

**PageFactory + @FindBy** — element locators are declared at the top of each
page class, making them easy to update when the UI changes.

**ConfigReader** — all environment-specific values (URL, credentials, timeouts)
are stored in `config.properties` and never hardcoded in test classes.

---

## Application under test

**OrangeHRM Demo** — [opensource-demo.orangehrmlive.com](https://opensource-demo.orangehrmlive.com)
An open source HR management system used as a demo environment for
practicing test automation on a real-world enterprise application.