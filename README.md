# Secure Link Manager

A full-stack web application for URL shortening and link administration. 

### Key Features
* **URL Shortening:** Instantly convert long URLs into compact, shareable links.
* **Analytics:** Track the total number of redirections for every generated link.
* **Access Control:** Secure sensitive URLs with optional password protection.

### Tech Stack
* **Backend:** Java, Spring Boot
* **Database:** H2 In-Memory Database
* **Frontend:** HTML, Bootstrap 5.3
* **Build Tool:** Gradle

### Quick Start
Clone the repo and run with Gradle:
`./gradlew bootRun`

**Recommended**
Change the password and username for the database in:

[properties.yaml](src/main/resources/application.yaml)

Access the app at `http://localhost:8080`.
