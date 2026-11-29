# Enterprise REST Assured API Test Automation Architecture

[![REST API Test Automation Pipeline](https://github.com/sdet-kadarisuresh/sdet-api-automation-framework/actions/workflows/api-tests.yml/badge.svg)](https://github.com/sdet-kadarisuresh/sdet-api-automation-framework/actions/workflows/api-tests.yml)
![Java](https://img.shields.io/badge/Java-17%2B-orange.svg)
![REST Assured](https://img.shields.io/badge/REST%20Assured-5.5.0-green.svg)
![TestNG](https://img.shields.io/badge/TestNG-7.10.2-blue.svg)
![Jackson](https://img.shields.io/badge/Jackson-2.17.2-yellow.svg)
![Allure](https://img.shields.io/badge/Reporting-Allure-purple.svg)

A production-grade, microservices API test automation framework built using **Java 17, REST Assured, Jackson Databind, and TestNG**, validating the industry standard benchmark **[Restful-Booker API](https://restful-booker.herokuapp.com/)**.

Demonstrating core SDET backend testing competencies: **POJO Serialization/Deserialization, Dynamic Builder Pattern Data Payloads, Strict JSON Schema Validation, Request & Response Specification Builders, Tokenized Auth Session Lifecycle, and GitHub Actions CI/CD.**

---

## 🏛️ System Architecture

```mermaid
flowchart TD
    subgraph Test Layer
        TS1[TestNG Suites: smoke.xml / regression.xml / parallel.xml]
        TS2[Tests: Auth / Create / Get / Update / Delete / Security]
    end

    subgraph Service & Client Layer
        AC[AuthClient: Token Management]
        BC[BookingClient: CRUD Operations]
    end

    subgraph Request & Response Specifications
        RSB[SpecBuilder: BaseURI / JSON Headers / Allure Filter]
        RES[SpecBuilder: Expected Status Codes & Logging]
    end

    subgraph Data & Schema Engine
        POJO[Jackson POJOs: Request & Response Models]
        BDR[Builder Pattern TestDataGenerator: JavaFaker]
        JSV[JSON Schema Validator: Draft-07 Strict Schemas]
    end

    subgraph Observability
        ALR[Allure RestAssured Filter: Curl & HTTP Payloads]
        LOG[Log4j2 Rolling File Logging]
    end

    TS1 --> TS2
    TS2 --> AC & BC
    AC & BC --> RSB & RES
    TS2 --> POJO & BDR & JSV
    RSB --> ALR & LOG
```

---

## 🎯 Test Scenarios & Endpoints Covered

| Test Class | Method / Scenario | Endpoint | HTTP Method | Validations |
| :--- | :--- | :--- | :--- | :--- |
| **AuthTests** | `testSuccessfulAuthTokenGeneration` | `/auth` | POST | 200 OK, non-empty JWT token |
| **AuthTests** | `testAuthFailureWithInvalidCredentials` | `/auth` | POST | 200 OK, `token=null`, `reason="Bad credentials"` |
| **AuthTests** | `testAuthResponseMatchesJsonSchema` | `/auth` | POST | Strict contract validation against `auth-response-schema.json` |
| **CreateBookingTests** | `testCreateBookingWithValidPayload` | `/booking` | POST | 200 OK, dynamic ID generated, payload integrity verified |
| **CreateBookingTests** | `testCreateBookingResponseMatchesJsonSchema`| `/booking` | POST | Nested schema validation (`bookingdates`, integer price, booleans) |
| **GetBookingTests** | `testGetBookingById` | `/booking/{id}` | GET | 200 OK, deserialized POJO attributes match created record |
| **GetBookingTests** | `testGetBookingsWithQueryParams` | `/booking?firstname=...` | GET | 200 OK, filtered array returns matching booking references |
| **GetBookingTests** | `testGetNonExistentBookingReturns404` | `/booking/{id}` | GET | 404 Not Found response |
| **UpdateBookingTests** | `testFullUpdateBookingWithPut` | `/booking/{id}` | PUT | 200 OK, Auth Cookie injection, complete entity update |
| **UpdateBookingTests** | `testPartialUpdateBookingWithPatch` | `/booking/{id}` | PATCH | 200 OK, Auth Cookie injection, partial field update (`additionalneeds`) |
| **UpdateBookingTests** | `testUpdateWithoutTokenReturnsForbidden` | `/booking/{id}` | PUT | 403 Forbidden security boundary check |
| **DeleteBookingTests** | `testDeleteBookingWithAuthToken` | `/booking/{id}` | DELETE | 201 Created status, followed by GET verifying 404 deletion |
| **DeleteBookingTests** | `testDeleteWithoutTokenReturnsForbidden` | `/booking/{id}` | DELETE | 403 Forbidden security boundary check |

---

## 🛡️ Reliability Decisions (Senior API Engineering)

1. **POJO Serialization over Raw JSON Strings / Maps**
   - *Problem:* Passing raw JSON strings or loose `HashMap<String, Object>` leads to typo errors, broken refactoring, and no compile-time type safety.
   - *Decision:* Jackson POJOs (`BookingRequest`, `BookingDates`, `BookingResponse`) paired with the Builder pattern provide strongly-typed models that auto-serialize to JSON.

2. **Automated JSON Schema Contract Enforcement**
   - *Problem:* Status 200 tests often pass even when a backend microservice introduces breaking field name changes or alters data types (e.g., string instead of integer).
   - *Decision:* Every major endpoint response is validated against strict JSON Schema definitions (`json-schema-validator`) ensuring contract integrity.

3. **Centralized `SpecBuilder` with Embedded Allure Filters**
   - *Problem:* Repetitive `given().header(...).contentType(...)` boilerplate across every test method.
   - *Decision:* `SpecBuilder` provides reusable, pre-configured `RequestSpecification` and `ResponseSpecification` instances with `AllureRestAssured` automatically capturing cURL commands, headers, and bodies into the Allure report.

4. **Dynamic Data Isolation with JavaFaker**
   - *Problem:* Static test data causes test collisions when running in parallel.
   - *Decision:* `TestDataGenerator` creates unique names, randomized price ranges, and valid future date ranges for each test run, ensuring 100% thread independence.

---

## 🚀 Execution & Command Reference

```bash
# 1. Clone repository
git clone https://github.com/sdet-kadarisuresh/sdet-api-automation-framework.git
cd sdet-api-automation-framework

# 2. Run Smoke Suite
mvn clean test -DsuiteXmlFile=src/test/resources/testng-suites/smoke.xml

# 3. Run Full Regression Suite
mvn clean test -DsuiteXmlFile=src/test/resources/testng-suites/regression.xml

# 4. Run Multi-Threaded Parallel Execution (4 Threads)
mvn clean test -DsuiteXmlFile=src/test/resources/testng-suites/parallel.xml

# 5. Generate and Serve Allure HTML Report
mvn allure:serve
```

---

## 📁 Repository Directory Structure

```
sdet-api-automation-framework/
├── .github/workflows/
│   └── api-tests.yml            # Automated GitHub Actions CI pipeline
├── src/
│   ├── main/
│   │   ├── java/com/sdet/api/
│   │   │   ├── clients/         # AuthClient, BookingClient
│   │   │   ├── config/          # Owner API ApiConfig & ConfigFactory
│   │   │   ├── constants/       # Endpoints & ApiConstants
│   │   │   ├── models/          # Jackson POJO Request & Response classes
│   │   │   ├── specs/           # Centralized Request & Response SpecBuilder
│   │   │   └── utils/           # TestDataGenerator with Faker
│   │   └── resources/
│   │       ├── config/          # staging.properties, dev.properties
│   │       ├── log4j2.xml       # Enterprise logging configuration
│   │       └── schemas/         # auth & booking JSON schemas
│   └── test/
│       ├── java/com/sdet/api/tests/
│       │   ├── auth/            # Authentication & Token tests
│       │   ├── base/            # BaseTest suite setup & token provisioning
│       │   └── booking/         # Create, Get, Update, Delete & Security tests
│       └── resources/
│           └── testng-suites/   # smoke.xml, regression.xml, parallel.xml
├── pom.xml
└── README.md
```

---

## 🤝 Author
**Suresh Kadari**  
- **GitHub:** [@sdet-kadarisuresh](https://github.com/sdet-kadarisuresh)  
- **Role:** Senior Software Development Engineer in Test (SDET)
