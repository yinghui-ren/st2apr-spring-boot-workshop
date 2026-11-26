# Spring Boot Workshop Report

### Q1.7 What does the IDE do before and while starting the application?

Before running the app, the IDE gets the Maven dependencies and compiles the code if needed. It then runs the main class. Spring Boot starts the application context, finds the components, and starts the embedded web server.

### Q1.8 What does “Tomcat started on port 8080 with context path '/'” mean? Who installed Tomcat?

It means the app is available through Tomcat on port 8080, starting at the server's root path. Tomcat comes from the `spring-boot-starter-web` dependency, so I did not install it separately.

### Q1.10 What are the roles of `@SpringBootApplication` and `SpringApplication.run(...)`?

`@SpringBootApplication` enables Spring Boot configuration and auto-configuration, and tells Spring where to look for components. `SpringApplication.run(...)` starts the application context and the app itself.

### Q1.11 Why must the application be restarted after a code change?

The running app is using the classes it loaded at startup. Changing a source file does not usually update those classes in the running process, so I need to restart the app to use the change. DevTools can restart it automatically when configured.

### Q2.3 Which annotations are needed, and what happens under the hood?

`@RestController` tells Spring that this class handles web requests and that its return values go in the response body. `@GetMapping("/programmers")` connects a GET request for that URL to the method. Spring MVC finds this mapping at startup and calls the method when a matching request arrives.

### Q2.4 Why is printing the values in `main` a bad idea?

Printing from `main` only writes to the console; it does not give a client an HTTP endpoint. `main` starts the app, while a controller handles requests. Keeping those jobs separate makes the code easier to follow.

### Q2.7 Who converts the returned Java objects to JSON, and when?

Spring MVC uses Jackson to turn the returned `Programmer` objects into JSON when it builds the HTTP response. I can return Java objects from the controller instead of creating JSON strings myself.

### Q3.1 What is Spring Boot trying to do when the application fails before datasource configuration?

Adding Spring Data JPA makes Spring Boot try to configure a database connection and JPA at startup. Without a JDBC URL or an embedded database, it does not know what database to connect to, so startup fails. I then configured the MariaDB connection in `application.properties`.

### Q3.2 Where does `jakarta.persistence` come from, and why `jakarta` instead of `javax`?

The JPA annotations come from the Jakarta Persistence API, included through `spring-boot-starter-data-jpa`. Spring Boot 3 uses the `jakarta.*` package names. Older examples may use `javax.persistence` because they were written for earlier versions.

### Q3.3 How is a JPA entity different from a POJO, and how are its fields mapped?

A POJO is a regular Java object. An entity is a Java object that JPA can save to and load from the database. In my code, `@Table(name = "programmer")` maps the `Programmer` class to the `programmer` table. The naming strategy maps fields such as `lastName` to columns such as `last_name`.

### Q3.4 Where do the repository methods come from?

Methods such as `findAll`, `findById`, `save`, and `deleteById` are provided by `JpaRepository`. Spring Data JPA creates the repository implementation when the app starts, so I do not have to write those basic database operations myself.

### Q3.5 Why prefer constructor injection over field injection?

With constructor injection, the required dependencies are visible in the constructor and can be stored in `final` fields. It also makes the class easier to instantiate in a test. Field injection hides those dependencies inside the class.

### Q4.1 What is the difference between PUT and PATCH, and which fits a replacement?

PUT sends a replacement representation for the resource; PATCH changes only selected fields. My update endpoint receives the full programmer object, so PUT fits this operation.

### Q4.2 Where does `@Transactional` make sense, and what happens when it is used?

I would put `@Transactional` on a service operation that needs several database steps to succeed together, such as loading a programmer and updating it. Spring commits the transaction if the method succeeds and rolls it back if an unchecked exception is thrown. This keeps the update from being left halfway done if something fails.
