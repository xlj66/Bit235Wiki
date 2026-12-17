<!--
  Student Name : XUELIJIE
  Student ID   : 1580892
  Subject      : BIT235
  Assessment   : Assessment 2 - Part A - Wiki Administrator Login
  File         : README.md - how to build, run and explain the project
-->

# BIT235 – Assessment 2 Part A: Wiki Administrator Login

XUELIJIE – 1580892

A Spring Boot application that shows the first stage of the Wiki: a login screen that
authenticates an administrator against a hard-coded username and password, plus the
welcome page and a shared error page.

## 1. Requirements

| Tool | Version used |
| --- | --- |
| JDK | 21 |
| Spring Boot | 3.5.16 |
| Build tool | Maven 3.9.x |
| View engine | Thymeleaf |

## 2. Build and run

```bash
# from the folder that contains pom.xml
mvn clean package          # compiles the code and runs the automated tests
mvn spring-boot:run        # starts the application
# or
java -jar target/Bit235Wiki-1.0.0.jar
```

Then open <http://localhost:8080> in a browser.

In IntelliJ IDEA: **File → Open** → select the `pom.xml` → wait for Maven to import →
run the `WikiApplication` class.

## 3. Login credentials (hard-coded for Part A)

| Field | Value |
| --- | --- |
| Username | `xuelijie` |
| Password | `123` |

The two values live in one place only: `CredentialRepository.ACCEPTED_USERNAME` and
`CredentialRepository.ACCEPTED_PASSWORD`.

## 4. Pages and URLs

| URL | Method | What happens |
| --- | --- | --- |
| `/` | GET | Redirects to `/login` |
| `/login` | GET | Shows the login form |
| `/login` | POST | Validates the form → redirects to `/welcome` or redisplays `/login` with an error message |
| `/welcome` | GET | Protected welcome page (redirects to `/login` if there is no session) |
| `/logout` | GET | Invalidates the session and returns to `/login` with a notice |
| any unknown URL | GET | Shared error page (`templates/error.html`), e.g. `/no-such-page` |

## 5. Project structure (MVC + layered design)

```text
src/main/java/au/edu/mp/bit235/wiki
├── WikiApplication.java                          Spring Boot entry point
├── controller/LoginController.java              Controller (C) – URL mapping & request handling
├── service/AuthenticationService.java           Service contract
├── service/impl/AuthenticationServiceImpl.java  Service (business rules: validation)
├── repository/CredentialRepository.java         Repository – where credentials are stored
└── model/LoginRequest.java, Credential.java     Model (M) – data objects

src/main/resources
├── templates/login.html                         View (V) – login screen
├── templates/welcome.html                       View – welcome message after login
├── templates/error.html                         View – error page
├── static/css/style.css                         Styling of all pages
└── application.properties                       Port, Thymeleaf and session settings
```

## 6. Request flow when the user clicks “Login”

1. The browser posts `username` and `password` to `/login`.
2. `LoginController.processLogin` receives them in a `LoginRequest` object
   (`@ModelAttribute` binds the form fields automatically).
3. The controller asks `AuthenticationService.isValidUser(...)` – it does **not** compare
   the password itself.
4. `AuthenticationServiceImpl` rejects blank input, then asks
   `CredentialRepository.findByUsername(...)` for the stored credential and compares the
   passwords with `equals()`.
5. If the result is `true` the controller stores the user name in the `HttpSession` and
   returns `redirect:/welcome` (Post-Redirect-Get, so a refresh cannot resubmit the form).
   If it is `false` an `errorMessage` is added to the `Model` and the same `login` view is
   rendered again with the error banner.
6. `welcome.html` reads `${username}` from the `Model` and greets the administrator;
   `error.html` is used by Spring Boot for any other error (404, 500, …).

## 7. Tests

`src/test/java/.../LoginFlowTest.java` uses `@SpringBootTest` + `MockMvc` to check:

* the login page is served (task a),
* correct credentials redirect to `/welcome` (task b and c),
* a wrong password and blank fields show the error message (task c),
* `/welcome` is not reachable without a session.

Run them with `mvn test`.

## 8. Class-level comments

Every Java file explains each command at least once, with a header comment showing the
student name and student ID. The HTML and CSS files carry the same header.

## 9. References and acknowledgement

* Spring Boot Reference Documentation – <https://docs.spring.io/spring-boot/index.html>
* Spring Framework – *Web MVC* (annotated controllers, `@ModelAttribute`, `Model`) –
  <https://docs.spring.io/spring-framework/reference/web/webmvc.html>
* Thymeleaf Documentation – *Standard Dialect* – <https://www.thymeleaf.org/documentation.html>
* MDN Web Docs – *HTML forms* and *CSS gradients* – <https://developer.mozilla.org/>

The code was written for this assessment with AI assistance used as a development
support tool, as permitted by the subject outline; the structure, logic and comments have
been reviewed so they can be explained during the demonstration.
