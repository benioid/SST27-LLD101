# Exercise ex10

How to run:
```bash
cd src
javac Demo10.java
java Demo10
```

Tasks:
- Identify the SOLID violation(s)
- Refactor to comply with all SOLID principles
- Keep behavior; add a tiny demo/test

## Solution

**Problem**: The `ReportService` was violating the **Dependency Inversion Principle (DIP)** by directly instantiating a concrete logger:

```java
void generate(){
    ConsoleLogger logger = new ConsoleLogger(); // hard dependency
    logger.log("Generating daily report...");
    System.out.println("Report contents...");
}
```

This created tight coupling between the high-level `ReportService` and the low-level `ConsoleLogger`, making it impossible to:
- Log to different outputs (files, databases, remote services)
- Test the service without actual console output
- Configure logging behavior dynamically

**Solution**: I applied DIP by introducing a logging abstraction:

1. **`Logger`** interface - Abstraction for logging behavior
2. **Concrete implementations**:
   - `ConsoleLogger` - Logs to console (original behavior)
   - `FileLogger` - Logs to files (showing extensibility)
3. **`ReportService`** now depends on the Logger interface
4. **Constructor injection** - Logger is provided from outside

**Benefits**:
- **Flexible logging**: Can log to console, files, databases, cloud services, etc.
- **Testable**: Can inject mock loggers to verify logging behavior
- **Configurable**: Can change logging destination without code changes
- **Maintainable**: Logging logic separated from business logic

**Key Changes**:
- Created `Logger` interface as abstraction
- Made existing `ConsoleLogger` implement the interface
- Added `FileLogger` to demonstrate multiple implementations
- Modified `ReportService` to accept Logger via constructor
- Updated demo to show different logging strategies

**Real-world Applications**:
- **Logging frameworks**: Log4j, SLF4J use this exact pattern
- **Cloud applications**: Can log to CloudWatch, Application Insights, etc.
- **Testing**: Mock loggers for unit tests, real loggers for integration tests
- **Configuration**: Switch log levels and destinations via config files

**The Power of DIP**: By depending on abstractions instead of concrete classes, we've made our code incredibly flexible. Want to log to Slack? Just create `SlackLogger implements Logger` - no changes to `ReportService` needed!

**Design Insight**: This is why dependency injection frameworks are so popular - they make it easy to wire up these abstractions at runtime.
