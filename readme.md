Spring REST Demo
A professionally structured, modular Spring Boot project featuring REST API, validation, error handling, and integration testing.

🔧 Technologies
Java 17, Spring Boot 3.x

Modular architecture: api, core, web

Maven with centralized parent POM

Jakarta Bean Validation

JUnit 5, MockMvc, @WebMvcTest

Error handling via @ControllerAdvice

OAuth2 login with GitHub

📦 Module Structure
spring-rest-demo/
├── api/   → DTOs and shared interfaces
├── core/  → Business logic and services
├── web/   → REST controllers and web configuration

```
🚀 Endpoints
Method	Path	Description
GET	/api/users	Retrieve all users
POST	/api/users	Register a new user
GET	/api/users/user	Return authenticated GitHub user info
```
🔐 OAuth2 Login with GitHub
This backend integrates OAuth2 login using Spring Security and GitHub as the identity provider. It demonstrates real-world authentication flow with:

Secure /login/oauth2/code/github endpoint via Spring Security

Custom /api/users/user endpoint to expose authenticated GitHub user info

Session-based authentication with CSRF protection and logout support

Device Flow–ready architecture for future CLI or mobile integrations

✅ Try it live: http://localhost:8080/api/users/user (after logging in via GitHub)
```
Setup
Create a GitHub OAuth App and set the following environment variables:
export GITHUB_CLIENT_ID=your-client-id
export GITHUB_CLIENT_SECRET=your-client-secret
```
🧪 Test Coverage
This module includes comprehensive MockMvc-based unit tests for the UserController, covering:

Scenario	Status Code	Test Method
Successful user registration	200 OK	shouldRegisterUserSuccessfully()
Invalid user input (validation error)	400 Bad Request	shouldReturn400WhenUserDtoIsInvalid()
Duplicate user (business exception)	409 Conflict	shouldReturn409WhenUserAlreadyExists()
Unexpected server error	500 Internal Server Error	shouldReturn500OnUnexpectedError()
Fetching all users	200 OK	shouldReturnListOfUsers()
🧪 Tests are isolated using @WebMvcTest and @MockBean, with Spring Security filters disabled for controller focus.
```
⚠️ Error Handling Example
{
  "timestamp": "2025-10-26T18:40:00",
  "status": 400,
  "errors": {
    "name": "must not be blank",
    "email": "must be a well-formed email address"
  }
}
```
📄 Build & Run
mvn clean install
mvn spring-boot:run -pl web
```
📚 Extras
application.yml with logging and profile support

Easily extendable with persistence, security, or Swagger`