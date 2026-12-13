# CJade Shop

**Fashion E-Commerce and Retail Sales Management System**

CJade Shop is an independently developed graduation project
designed to support online fashion shopping and in-store
retail sales management.

## Key Features

- Online shopping and shopping cart management
- In-store sales and invoice management
- Product catalog and product variant management
- Order processing and tracking
- Customer and employee management
- Promotions and vouchers
- Product returns and sales statistics
- Role-based access control

## Technology Stack

| Category | Technology |
| --- | --- |
| Language | Java 11 |
| Backend | Spring Boot 2.7, Spring MVC |
| Security | Spring Security, BCrypt |
| Data Access | Spring Data JPA, QueryDSL |
| Database | MySQL |
| Frontend | Thymeleaf, HTML, CSS, JavaScript |
| Build Tool | Maven |

## System Architecture

```mermaid
flowchart TD
    A[Customer Storefront] --> C[Spring MVC]
    B[Admin Management Interface] --> C
    C --> D[Business Logic]
    D --> E[Spring Data JPA and QueryDSL]
    E --> F[(MySQL)]
```

## Repository Structure

- src/main/java/com/cjade: Java application source
- src/main/resources/templates: Thymeleaf templates
- src/main/resources/static: Frontend resources
- src/test: Test source directory
- pom.xml: Maven dependencies and build configuration

## Security and Configuration

This repository is a sanitized portfolio edition
of the original graduation project.

Hardcoded credentials have been replaced with environment
variables. Historical credentials, runtime uploads and
local diagnostic files are excluded from this edition.

| Environment Variable | Purpose |
| --- | --- |
| CJADE_DB_URL | MySQL connection URL |
| CJADE_DB_USERNAME | Database username |
| CJADE_DB_PASSWORD | Database password |
| CJADE_MAIL_USERNAME | SMTP username |
| CJADE_MAIL_PASSWORD | SMTP password |
| CJADE_GOOGLE_CLIENT_ID | Google OAuth client ID |
| CJADE_GOOGLE_CLIENT_SECRET | Google OAuth secret |
| CJADE_VNPAY_HASH_SECRET | VNPay signing secret |
| CJADE_DEMO_ADMIN_PASSWORD | Demo administrator password |
| CJADE_DEMO_STAFF_PASSWORD | Demo staff password |
| CJADE_DEMO_CUSTOMER_PASSWORD | Demo customer password |

Configure these values securely in the local environment.
Never commit actual credentials to Git.

Demo accounts are created only when all three demo
passwords are configured with at least 12 characters.

The legacy client-side GHN shipping integration is
disabled in this portfolio edition. A secure server-side
integration is required before enabling it again.

External payment, email and OAuth integrations require
valid service configuration.

## Getting Started

### Prerequisites

- JDK 11
- MySQL
- Maven Wrapper
- Git

### Build

On Windows:

```powershell
.\mvnw.cmd clean compile
```

On Linux or macOS:

```bash
./mvnw clean compile
```

### Run

Configure a local MySQL database, the required environment
variables and the application storage directory before
starting the application.

```powershell
.\mvnw.cmd spring-boot:run
```

Runtime uploads and original product images are not included
in this portfolio edition.

## Verification

| Verification | Result |
| --- | --- |
| Java compilation | Passed |
| Java source files compiled | 296 |
| Gitleaks source scan | No findings |
| Verification date | December 14, 2026 |

Compilation and secret scanning have been completed.
Full runtime, integration and end-to-end testing have
not been verified for this portfolio edition.

## Project Contribution

Independently completed as an individual graduation project.

## Project Status

Academic software engineering portfolio project.
Not intended for production deployment without further
security review and testing.

## Author

Developed by ntc244.

GitHub: https://github.com/ntc244
