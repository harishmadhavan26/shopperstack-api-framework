🛒 ShopperStack API Automation Framework
🚀 Overview
This is a REST Assured + Cucumber BDD API Automation Framework developed to test ShopperStack backend APIs.
The framework is designed with a modular architecture to ensure reusability, maintainability, and scalability for API automation.

Tech Stack
Java
REST Assured
Cucumber (BDD)
TestNG
Maven
POJO Classes
JSON

Project Structure

shopperstack-api-framework
│
├── .settings
├── .classpath
├── .project
├── .gitignore
├── pom.xml
│
└── src
    └── test
        ├── java
        │   ├── endpoints
        │   ├── hooks
        │   ├── payloads
        │   ├── pojo
        │   ├── runners
        │   ├── specifications
        │   ├── stepdefinitions
        │   └── utils
        │
        └── resources
            └── features
                └── e2e.feature

Test Design Approach

BDD approach using Cucumber feature files
Step Definitions mapped to API actions
POJO classes for request/response handling
Request specifications for reusable API configuration
Utility layer for common functions

Hooks for setup and teardown
Hooks
Before Scenario → Setup base URI, configs


After Scenario → Cleanup execution context

▶️ How to Run
1️⃣ Clone Repository
git clone https://github.com/harishmadhavan26/shopperstack-api-framework.git
2️⃣ Install Dependencies
mvn clean install
3️⃣ Execute Tests
mvn test

📊 Reports

Cucumber execution report
Console logs
Request & response validation logs

📈 Key Highlights

REST Assured API automation
Cucumber BDD framework
Clean layered architecture
Reusable request specification
POJO-based payload design
Modular step definition structure
Scalable project setup using Maven

👨‍💻 Author
Harish Madhavan
QA Automation Engineer
GitHub: https://github.com/harishmadhavan26


