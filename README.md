# My Spring Boot Application

This is a simple Spring Boot application that demonstrates how to create a RESTful web service.

## Project Structure

```
my-spring-boot-app
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── demo
│   │   │               ├── DemoApplication.java
│   │   │               ├── controller
│   │   │               │   └── HelloController.java
│   │   │               ├── service
│   │   │               │   └── HelloService.java
│   │   │               └── model
│   │   │                   └── Greeting.java
│   │   └── resources
│   │       ├── application.properties
│   │       ├── static
│   │       └── templates
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── demo
│                       └── DemoApplicationTests.java
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .mvn
│   └── wrapper
│       ├── maven-wrapper.jar
│       └── maven-wrapper.properties
├── .gitignore
└── README.md
```

## Setup Instructions

1. **Clone the repository**:
   ```
   git clone <repository-url>
   cd my-spring-boot-app
   ```

2. **Build the project**:
   ```
   ./mvnw clean install
   ```

3. **Run the application**:
   ```
   ./mvnw spring-boot:run
   ```

4. **Access the application**:
   Open your browser and navigate to `http://localhost:8080/greeting` to see the greeting message.

## Usage

This application provides a simple REST endpoint that returns a greeting message. You can customize the greeting message by modifying the `HelloService` class.

## License

This project is licensed under the MIT License.