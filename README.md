### ss-demo2 — Spring Security demo (Spring Boot)

#### Overview
This repository contains a minimal Spring Boot application that demonstrates:
- HTTP endpoints built with Spring Web MVC
- Basic authentication and request authorization with Spring Security
- Simple controller- and security-focused tests with Spring Boot Test, MockMvc, and Spring Security Test

Exposed endpoints:
- `GET /about` — public endpoint that returns a static message
- `GET /greeting` — secured endpoint; returns `Hello, <username>!` for an authenticated user

Entry point: `ibs.training.spring.security.ssdemo2.SsDemo2Application`.


#### Tech stack
- Language: Java 21
- Framework: Spring Boot (parent `org.springframework.boot:spring-boot-starter-parent:4.0.0`)
- Starters used:
  - `spring-boot-starter-webmvc`
  - `spring-boot-starter-security`
  - `spring-boot-starter-actuator`
- Test dependencies:
  - `spring-boot-starter-webmvc-test`
  - `spring-boot-starter-actuator-test`
  - `spring-security-test`
- Database driver: `org.postgresql:postgresql` (runtime). The datasource is currently commented out; the app runs without a database.
- Build tool: Maven (Maven Wrapper included: `mvnw`/`mvnw.cmd`)


#### Requirements
- JDK 21+
- (Optional) Docker and Docker Compose, if you want to spin up a PostgreSQL container from `compose.yaml`


#### Configuration
Application configuration: `src/main/resources/application.yaml`

Built-in user (for demo/testing), defined in `application.yaml`:
```
spring.security.user:
  name: Vasya
  password: qwerty123
  roles: ADMIN,USER
```

With default configuration:
- `/about` is permitted to all (no authentication)
- all other endpoints, including `/greeting`, require authentication (HTTP Basic by default)


#### How to run
Using Maven Wrapper (recommended):
```
./mvnw spring-boot:run
```

Or build a jar and run it:
```
./mvnw clean package
java -jar target/ss-demo2-0.0.1-SNAPSHOT.jar
```

By default the application listens on `http://localhost:8080`.

Quick check:
- `curl http://localhost:8080/about` → should return `Lorem ipsum dolor sit amet`
- `curl -u Vasya:qwerty123 http://localhost:8080/greeting` → should return `Hello, Vasya!`


#### Scripts and common Maven commands
- Run app: `./mvnw spring-boot:run`
- Run tests: `./mvnw test`
- Verify (build + tests): `./mvnw verify` (default goal)
- Build jar: `./mvnw package`


#### Environment variables
The app itself does not require env vars for the default in-memory run.

Optional (when enabling the datasource in `application.yaml`):
- `POSTGRES_DB`
- `POSTGRES_USER`
- `POSTGRES_PASSWORD`

Docker Compose (`compose.yaml`) expects an env file at `./.mvn/.env` if you choose to use it.

TODOs:
- Provide a sample `.env` file (e.g., `./.mvn/.env.example`) with `POSTGRES_DB`, `POSTGRES_USER`, `POSTGRES_PASSWORD`.
- Uncomment and verify the Spring `datasource` section in `application.yaml` if DB usage is desired.
- In `compose.yaml`, consider mapping the Postgres port explicitly: `"5432:5432"`.


#### Tests
Notable tests:
- `src/test/java/ibs/training/spring/security/ssdemo2/AboutTest.java` — verifies `/about` and `/greeting` behavior, including auth requirements
- `src/test/java/ibs/training/spring/security/ssdemo2/SsDemo2ApplicationTests.java` — application context test

Run the full test suite:
```
./mvnw test
```


#### Project structure (selected)
```
.
├── pom.xml
├── compose.yaml
├── src
│  ├── main
│  │  ├── java/ibs/training/spring/security/ssdemo2/
│  │  │  ├── SsDemo2Application.java         # Application entry point + security filter chain
│  │  │  └── controllers/AboutController.java # /about (public), /greeting (secured)
│  │  └── resources/application.yaml          # App config; demo user; optional DB config (commented)
│  └── test
│     └── java/ibs/training/spring/security/ssdemo2/
│        ├── AboutTest.java                   # Controller/security tests
│        └── SsDemo2ApplicationTests.java     # Context load test
├── mvnw, mvnw.cmd                            # Maven Wrapper scripts
└── lombok.config
```


#### License
No license file was detected in this repository.

TODO: Add a `LICENSE` file and specify the project license here.


#### Notes
- Spring Boot parent version is set to `4.0.0` in `pom.xml`.
- The project uses HTTP Basic security defaults configured via a `SecurityFilterChain` bean in `SsDemo2Application`.
