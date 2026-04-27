# Order Notification System

A Spring Boot event-driven application that demonstrates the publisher-subscriber pattern for processing order placements and sending customer notifications.

## 📋 Project Description

The **Order Notification System** is a learning project showcasing how to build a decoupled, event-driven architecture using Spring Boot. When an order is placed, the system publishes an event that is asynchronously handled by notification listeners to send confirmations to customers via email.

**Development Methodology**: This project was completed using **Test-Driven Development (TDD)** principles, with comprehensive tests written before and alongside the implementation code.

### Key Features

- **Test-Driven Development**: Complete TDD implementation with tests written before/alongside code
- **Event-Driven Architecture**: Decouples order processing from notification logic using Spring's `ApplicationEventPublisher` and `@EventListener`
- **Order Management**: Accept and process customer orders with email and phone information
- **Email Notifications**: Trigger email notifications automatically when orders are placed
- **Comprehensive Testing**: 6 test classes covering unit tests (with Mockito), integration tests (with Spring Boot Test), and edge cases
- **Modern Java Stack**: Uses Java 21 records and the latest Spring Boot 4.0.5
- **Lombok Integration**: Reduces boilerplate code with automatic getters, setters, and constructors

## 🏗️ Architecture

### System Design

```
OrderService (publishes event)
       ↓
    OrderPlacedEvent
       ↓
EmailNotificationListener (handles event)
       ↓
Email Notification Sent
```

### Core Components

| Component | Purpose |
|-----------|---------|
| `OrderService` | Business logic for order placement and event publishing |
| `Order` | Java Record representing an order entity |
| `OrderPlacedEvent` | Custom Spring event extending `ApplicationEvent` |
| `EmailNotificationListener` | Event listener that processes order notifications |

## 🚀 Getting Started

### Prerequisites

- **Java 21** or higher
- **Maven 3.6+**
- **Git** (optional, for cloning)

### Installation

1. **Clone or extract the project**:
   ```bash
   cd order-notification-system
   ```

2. **Build the project**:
   ```bash
   mvn clean install
   ```

   This command will:
   - Compile the source code
   - Run all unit and integration tests
   - Package the application

3. **Verify successful build**:
   - All tests should pass
   - A `.jar` file will be created in the `target/` directory

## 📦 Project Structure

```
order-notification-system/
├── src/
│   ├── main/
│   │   ├── java/com/learning/order_notification_system/
│   │   │   ├── OrderNotificationSystemApplication.java  (Main application entry)
│   │   │   ├── add/
│   │   │   │   └── Add.java                             (Utility class for testing)
│   │   │   └── events/
│   │   │       ├── event/
│   │   │       │   └── OrderPlacedEvent.java            (Custom event)
│   │   │       ├── listener/
│   │   │       │   └── EmailNotificationListener.java   (Event listener)
│   │   │       ├── model/
│   │   │       │   └── Order.java                       (Order entity - Record)
│   │   │       └── service/
│   │   │           └── OrderService.java                (Business logic)
│   │   └── resources/
│   │       └── application.properties                   (Configuration)
│   └── test/
│       └── java/com/learning/order_notification_system/
│           ├── add/
│           │   └── AddTest.java
│           └── events/
│               ├── event/
│               │   └── OrderPlacedEventTest.java
│               ├── listener/
│               │   └── EmailNotificationListenerTest.java
│               ├── service/
│               │   └── OrderServiceTest.java
│               └── OrderNotificationIntegrationTest.java
├── pom.xml                                               (Maven configuration)
├── README.md                                              (This file)
└── HELP.md                                                (Spring Boot generated help)
```

## 🧪 Test-Driven Development (TDD) Approach

This project was developed using **Test-Driven Development (TDD)** methodology, following the **Red-Green-Refactor** cycle:

### TDD Workflow Applied

1. **Red Phase** ❌:
   - Write tests first that define the expected behavior
   - Tests fail initially because functionality doesn't exist yet
   - Examples: `OrderServiceTest`, `EmailNotificationListenerTest`, `OrderNotificationIntegrationTest`

2. **Green Phase** ✅:
   - Write minimal implementation code to make tests pass
   - Focus on functionality, not optimization
   - All tests pass without errors

3. **Refactor Phase** 🔄:
   - Improve code quality, readability, and design
   - Ensure tests still pass after refactoring
   - Apply design patterns and best practices

### TDD Benefits Demonstrated in This Project

- **Quality Assurance**: Comprehensive test coverage (6 test classes covering unit, integration, and edge cases)
- **Design Validation**: Tests validate the event-driven architecture design
- **Regression Prevention**: Tests ensure changes don't break existing functionality
- **Documentation**: Tests serve as executable examples of how to use the code
- **Confidence**: Developers can refactor with confidence that tests will catch issues

### Test Categories Following TDD

| Test Type | Purpose | TDD Phase |
|-----------|---------|-----------|
| Unit Tests | Individual component testing (mocked dependencies) | Red → Green → Refactor |
| Integration Tests | End-to-end workflow validation | Green → Refactor |
| Edge Case Tests | Boundary conditions and error scenarios | Green → Refactor |

## 🔧 Running the Application

### Start the Application

```bash
mvn spring-boot:run
```

The application will:
1. Start the Spring Boot server
2. Execute the `CommandLineRunner` demo in the main application class
3. Place two test orders
4. Trigger email notifications for each order
5. Log the results to the console

**Example Console Output**:
```
=== Testing Order Notification System ===
Placing order for test@aol.com
Sending email to test@aol.com
Email sent to test@aol.com

---

Placing order for test2@aol.com
Sending email to test2@aol.com
Email sent to test2@aol.com
=== Testing Order Notification System Complete ===
```

## 🧪 Running Tests

### Run All Tests

```bash
mvn test
```

### Run Specific Test Class

```bash
mvn test -Dtest=OrderServiceTest
```

### Run with Coverage Report

```bash
mvn clean test
```

Then check the Surefire reports in `target/surefire-reports/`

### Test Categories

| Test Class | Type | Purpose |
|-----------|------|---------|
| `OrderNotificationSystemApplicationTests` | Unit | Context loading and basic Spring Boot tests |
| `AddTest` | Unit | Simple arithmetic utility testing |
| `OrderPlacedEventTest` | Unit | Event creation and properties validation |
| `OrderServiceTest` | Unit | Order service with mocked publisher (Mockito) |
| `EmailNotificationListenerTest` | Unit | Listener with mocked dependencies (Mockito) |
| `OrderNotificationIntegrationTest` | Integration | End-to-end order to notification flow |

### Testing Framework & Tools

- **JUnit 5**: Modern testing framework
- **Mockito**: For mocking dependencies with `@Mock`, `@InjectMocks`, and `@ExtendWith(MockitoExtension.class)`
- **AssertJ**: Fluent assertion API for readable test assertions
- **Spring Boot Test**: Integration testing with `@SpringBootTest`
- **Output Capture**: Testing console output with `CapturedOutput`

#### Mockito Configuration

The project includes explicit Mockito dependencies for robust version control:
- `mockito-core`: Core mocking library
- `mockito-junit-jupiter`: JUnit 5 integration for Mockito

These are properly configured in the Maven Surefire plugin to run all tests ending with `*Test.java` or `*Tests.java`.

## 📝 Configuration

### Application Properties

Located at: `src/main/resources/application.properties`

```properties
spring.application.name=order-notification-system
```

### Customization

You can extend the configuration by adding properties like:
- Logging levels
- Email service credentials (when implementing actual email sending)
- Database connection strings (if adding persistence)

## 🔄 Event Flow

1. **Order Placement**:
   ```java
   orderService.placeOrder("customer@example.com", "555-1234");
   ```

2. **Event Publishing**:
   - `OrderService` creates an `Order` object
   - Publishes `OrderPlacedEvent` via `ApplicationEventPublisher`

3. **Event Listening**:
   - Spring's event mechanism detects the published event
   - `EmailNotificationListener.handleOrderPlaced()` is invoked

4. **Notification Handling**:
   - Listener extracts customer email
   - Calls notification logic (currently logs to console)

## 🛠️ Dependencies

### Core Dependencies
- **Spring Boot 4.0.5**: Latest Spring Boot framework
- **Spring Web MVC**: Web framework for REST endpoints
- **Spring DevTools**: Live reload during development
- **Lombok**: Annotation-based boilerplate generation (Java 21+)

### Test Dependencies
- **Spring Boot Test**: Integration testing framework
- **JUnit 5 (Jupiter)**: Modern testing framework
- **Mockito Core**: Mocking framework for unit tests
- **Mockito JUnit Jupiter**: JUnit 5 integration for Mockito
- **AssertJ**: Fluent assertions library

### Build Tools
- **Maven**: Dependency and build management
- **Maven Compiler Plugin**: Configured for Java 21 with Lombok annotation processing
- **Spring Boot Maven Plugin**: Packages as executable JAR
- **Maven Surefire**: Test execution with proper memory allocation (1024m)

## ⚠️ Known Limitations & Future Improvements

### Current Limitations
1. **Email Sending**: Email notification currently only logs to console (placeholder implementation)
2. **No Database**: Orders are not persisted; each application restart clears data
3. **No REST API**: Application only runs demo via `CommandLineRunner`

### Recommended Enhancements
1. **Database Integration**:
   - Add Spring Data JPA with H2/PostgreSQL
   - Create `Order` entity with `@Entity` annotation
   - Implement `OrderRepository` interface

2. **Email Implementation**:
   - Add `spring-boot-starter-mail` dependency
   - Implement `JavaMailSender` for actual email sending
   - Add email templates with Thymeleaf

3. **REST API**:
   - Create `@RestController` for order endpoints
   - Add `@PostMapping("/orders")` endpoint
   - Implement request validation with `@Valid`

4. **Async Processing**:
   - Add `@Async` annotation to listener
   - Configure `TaskExecutor` for thread pools
   - Implement event result tracking

5. **Monitoring & Metrics**:
   - Add Spring Boot Actuator
   - Configure Micrometer metrics
   - Add health checks

6. **Error Handling**:
   - Implement `@ExceptionHandler` for REST endpoints
   - Add retry logic for failed notifications
   - Implement dead letter queues for failed events

## 🧑‍💻 Development

### IDE Setup
- **IntelliJ IDEA**: Recommended (supports Lombok with plugin)
- **Eclipse**: Requires Lombok plugin installation
- **VS Code**: Install "Extension Pack for Java" and Lombok plugin

### Code Style
- Java 21 modern features (records, sealed classes)
- Lombok annotations for reducing boilerplate
- Spring Boot best practices and conventions

### Debugging
Run with debug mode:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--debug"
```

## 📚 Resources

- [Spring Boot Official Documentation](https://spring.io/projects/spring-boot)
- [Spring Event Documentation](https://docs.spring.io/spring-framework/docs/current/reference/html/core.html#context-functionality-events)
- [Mockito Official Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Spring Boot Testing Guide](https://spring.io/guides/gs/testing-web/)

## 📄 License

This project is provided as-is for learning purposes.

## 👨‍🎓 Learning Outcomes

By studying this project, you'll learn:
- ✅ **Test-Driven Development (TDD)** - Red-Green-Refactor methodology in practice
- ✅ Event-driven architecture design patterns
- ✅ Spring's `ApplicationEvent` and `@EventListener` mechanism
- ✅ Unit testing with Mockito (`@Mock`, `@InjectMocks`, `ArgumentCaptor`)
- ✅ Integration testing with Spring Boot (`@SpringBootTest`, `CapturedOutput`)
- ✅ Writing testable code and designing for testability
- ✅ Java 21 features (Records, modern types)
- ✅ Maven configuration best practices
- ✅ Lombok annotation processing in builds
- ✅ How tests serve as living documentation

## 📞 Support

For issues or questions:
1. Check the `HELP.md` file for Spring Boot generated documentation
2. Review test cases for usage examples
3. Consult Spring Boot and Mockito official documentation

---

**Last Updated**: April 26, 2026  
**Java Version**: 21  
**Spring Boot Version**: 4.0.5  
**Maven Version**: 3.6+
