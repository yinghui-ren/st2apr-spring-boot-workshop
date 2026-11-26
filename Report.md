# Spring Boot Workshop Report

## Part 1 – Create and run the project

### Q1.7 What does the IDE do before and while starting the application?

Before starting, the IDE resolves the Maven dependencies and compiles the source code if needed. It then launches the configured Java main class. While the application starts, Spring Boot creates its application context, scans for components, configures the required beans, and starts the embedded web server.

### Q1.8 What does “Tomcat started on port 8080 with context path '/'” mean? Who installed Tomcat?

The embedded Tomcat server is listening for HTTP requests on port 8080. The context path `/` means the application is served from the root of that server. Spring Boot brings Tomcat into the project through the `spring-boot-starter-web` dependency; I do not need to install a separate Tomcat server.

### Q1.10 What are the roles of `@SpringBootApplication` and `SpringApplication.run(...)`?

`@SpringBootApplication` combines `@SpringBootConfiguration`, `@EnableAutoConfiguration`, and `@ComponentScan`. Together, they mark the configuration class, enable Spring Boot's automatic configuration, and scan this package and its subpackages for components. `SpringApplication.run(...)` bootstraps the Spring application context and starts the application.

### Q1.11 Why must the application be restarted after a code change?

The running JVM has already loaded the application classes and created the Spring beans. Editing a source file does not normally replace those loaded classes or rebuild the application context, so a restart is needed for the new code to take effect. Some development tools support automatic restart or reload, but that is a separate feature.

## Part 2 – The first endpoint

### Q2.3 Which annotations are needed, and what happens under the hood?

`@RestController` marks the class as a web controller whose return values are written to the response body. `@GetMapping("/programmers")` maps HTTP GET requests for that path to the method. Spring MVC discovers this mapping during startup and, when a request arrives, its dispatcher routes the request to the matching controller method.

### Q2.4 Why is printing the values in `main` a bad idea?

The `main` method should only start the application. Printing a response there does not expose an HTTP endpoint and mixes application startup with request handling. Keeping web behavior in a controller makes it easier to understand, reuse, and change independently.

### Q2.7 Who converts the returned Java objects to JSON, and when?

After the controller returns, Spring MVC uses an HTTP message converter. In this project, Jackson serializes the `Programmer` objects as JSON while Spring writes the HTTP response. The controller can return Java objects without manually building JSON strings.

## Part 3 – Persistence and layered architecture

### Q3.1 What is Spring Boot trying to do when the application fails before datasource configuration?

Adding Spring Data JPA activates persistence auto-configuration. Spring Boot tries to configure a `DataSource` and initialize JPA, but without a JDBC URL or an available embedded database it cannot determine how to connect. This shows that a starter brings in dependencies and automatic configuration, not just a library that remains inactive until called directly.

### Q3.2 Where does `jakarta.persistence` come from, and why `jakarta` instead of `javax`?

The JPA annotations come from the Jakarta Persistence API, brought in transitively by `spring-boot-starter-data-jpa`. Spring Boot 3 uses Jakarta EE APIs, which use the `jakarta.*` namespace. Older tutorials may use `javax.persistence` because they target earlier Java EE and Spring versions.

### Q3.3 How is a JPA entity different from a POJO, and how are its fields mapped?

A POJO is an ordinary Java object. A JPA entity is also a Java object, but JPA annotations make it a persistent object that Hibernate maps to database rows. `@Table(name = "programmer")` maps the class to the `programmer` table. Hibernate's naming strategy converts `lastName` to `last_name` and `favoriteBook` to `favorite_book`; explicit column names are not needed for those fields because the naming strategy supplies them.

### Q3.4 Where do the repository methods come from?

`JpaRepository` declares common persistence operations such as `findAll`, `findById`, `save`, and `deleteById`. Spring Data JPA detects the repository interface and creates a proxy implementation at runtime, backed by JPA and the configured entity manager.

### Q3.5 Why prefer constructor injection over field injection?

Constructor injection makes a class's required dependencies explicit and allows them to be `final`. It also makes the class easier to instantiate in a unit test without starting Spring. Field injection hides the dependency and relies on framework reflection to populate it.

## Part 4 – Full CRUD

### Q4.1 What is the difference between PUT and PATCH, and which fits a replacement?

PUT replaces the resource representation with the one supplied by the client. PATCH applies a partial change to the existing resource. Since this operation sends the complete programmer data to replace the existing data, PUT is the better fit.

### Q4.2 Where does `@Transactional` make sense, and what happens when it is used?

Transactions make sense around service operations that perform related database work, especially updates that read an existing programmer and then change and save it. They also make sense for multi-step create or delete operations when those steps must succeed or fail together. Simple reads can use read-only transactions where useful; repository methods already provide transactions for their own individual operations.

Spring applies transaction behavior around the service call: it starts a database transaction, commits when the method completes successfully, and rolls back by default when an unchecked exception escapes. This matters especially for update because the lookup and changes should behave as one unit; a failure must not leave a partially applied update.
