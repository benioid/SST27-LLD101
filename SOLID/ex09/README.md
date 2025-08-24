# Exercise ex09

How to run:
```bash
cd src
javac Demo09.java
java Demo09
```

Tasks:
- Identify the SOLID violation(s)
- Refactor to comply with all SOLID principles
- Keep behavior; add a tiny demo/test

## Solution

**Problem**: The `OrderController` was violating the **Dependency Inversion Principle (DIP)** by directly creating and depending on a concrete class:

```java
void create(String id){
    SqlOrderRepository repo = new SqlOrderRepository(); // hard dependency
    repo.save(id);
    System.out.println("Created order: " + id);
}
```

This high-level module (`OrderController`) was depending directly on a low-level module (`SqlOrderRepository`), making it:
- Hard to test (can't mock the repository)
- Inflexible (locked to SQL database)
- Violates DIP (should depend on abstractions, not concretions)

**Solution**: I applied the Dependency Inversion Principle by introducing an abstraction:

1. **`OrderRepository`** interface - Abstraction for order storage
2. **Concrete implementations**:
   - `SqlOrderRepository` - SQL database storage
   - `MongoOrderRepository` - MongoDB storage (showing extensibility)
3. **`OrderController`** now depends on the interface via constructor injection
4. **Dependency injection** - Dependencies are injected from outside

**Benefits**:
- **Testable**: Can inject mock repositories for unit testing
- **Flexible**: Can switch databases without changing controller code
- **Extensible**: Easy to add new storage types (Redis, DynamoDB, etc.)
- **Decoupled**: High-level logic separated from low-level details

**Key Changes**:
- Created `OrderRepository` interface as an abstraction
- Modified `OrderController` to accept repository via constructor
- Implemented multiple concrete repositories to show flexibility
- Updated demo to show dependency injection in action

**Real-world Impact**: This is the foundation of modern frameworks:
- **Spring**: Uses dependency injection containers
- **Testing**: Can inject mock repositories for fast unit tests
- **Microservices**: Can swap out data stores per environment
- **Cloud**: Can switch between different database services

**DIP in Action**: High-level modules (business logic) should not depend on low-level modules (database, file system). Both should depend on abstractions (interfaces).
