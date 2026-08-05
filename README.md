# Reverse String API

A small Spring Boot REST service that accepts a string via HTTP GET and
returns the reversed string as a JSON response.

## Stack

- Java 17
- Spring Boot 3.3.4 (Spring Boot Starter Web → Spring MVC + embedded Tomcat)
- Maven

## Project layout

```
reverse-string-api/
├── pom.xml
├── README.md
└── src
    ├── main
    │   ├── java/com/example/reversestringapi/
    │   │   ├── ReverseStringApiApplication.java   # @SpringBootApplication entry point
    │   │   ├── ReverseStringController.java       # @RestController exposing GET endpoints
    │   │   ├── StringReverseService.java           # reversal logic (@Service)
    │   │   └── ApiExceptionHandler.java            # @RestControllerAdvice error handling
    │   └── resources/application.properties
    └── test/java/com/example/reversestringapi/StringReverseServiceTest.java
```

## Build

Package into an executable jar with the Maven Spring Boot plugin:

```bash
mvn clean package
```

This produces `target/reverse-string-api.jar` (a self-contained "fat jar"
with an embedded Tomcat server — no external app server needed).

If you're using IntelliJ, you can run the same goal through the Maven tool
window (`Lifecycle → package`), or just run `ReverseStringApiApplication`
directly since Spring Boot apps are plain `public static void main` classes.

## Run

```bash
java -jar target/reverse-string-api.jar
```

The server starts on port 8080 by default (see `application.properties`).

Or, during development, skip packaging entirely:

```bash
mvn spring-boot:run
```

## Usage

Two equivalent endpoints are exposed:

**Query parameter style**

```bash
curl "http://localhost:8080/api/reverse?value=hello"
```

**Path variable style**

```bash
curl "http://localhost:8080/api/reverse/hello"
```

Both return:

```json
{
  "original": "hello",
  "reversed": "olleh"
}
```

Missing the `value` query param returns a `400 Bad Request`:

```json
{
  "error": "Missing required parameter: value"
}
```

## Tests

```bash
mvn test
```

## Notes on the tech choices

- **Spring → Spring Boot**: plain Spring MVC needs manual `DispatcherServlet`
  registration, a `web.xml` (or a `WebApplicationInitializer`), and an
  external servlet container (e.g. Tomcat) to deploy the WAR into. Spring
  Boot's `spring-boot-starter-web` auto-configures all of that and embeds
  Tomcat directly in the jar, so `java -jar` is all you need to run it —
  no separate app server install/deploy step.
- **Maven Spring Boot plugin**: repackages the normal Maven jar into an
  executable "fat jar" containing all dependencies, so `java -jar` works
  standalone.
