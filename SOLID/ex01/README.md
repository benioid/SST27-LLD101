# Exercise ex01

How to run:
```bash
cd src
javac Demo01.java
java Demo01
```

Tasks:
- Identify the SOLID violation(s)
- Refactor to comply with all SOLID principles
- Keep behavior; add a tiny demo/test

## Solution

**Problem**: The `OrderService` class was violating the **Single Responsibility Principle (SRP)** because it was handling multiple responsibilities:
- Tax calculation
- Email sending
- Database operations (order storage)

This made the class hard to maintain and test, and any change in one area would require modifying the entire class.

**Solution**: I broke down the responsibilities into separate, focused classes:

1. **`TaxCalculator`** - Handles only tax calculations
2. **`EmailService`** - Manages email-related operations (uses the existing `EmailClient`)
3. **`OrderRepository`** - Handles order persistence/storage
4. **`OrderService`** - Now only orchestrates the checkout process by coordinating these services

**Benefits**:
- Each class now has a single, clear responsibility
- Easy to test individual components in isolation
- Changes to tax logic don't affect email or database code
- New functionality can be added without modifying existing classes
- Follows dependency injection pattern for better flexibility

**Key Changes**:
- Extracted tax calculation logic into `TaxCalculator`
- Created `EmailService` wrapper around `EmailClient`
- Separated database logic into `OrderRepository`
- Modified `OrderService` constructor to accept dependencies
- Updated `Demo01` to wire up the dependencies
