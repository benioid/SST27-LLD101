# Exercise ex04

How to run:
```bash
cd src
javac Demo04.java
java Demo04
```

Tasks:
- Identify the SOLID violation(s)
- Refactor to comply with all SOLID principles
- Keep behavior; add a tiny demo/test

## Solution

**Problem**: The `PaymentService` was violating the **Open-Closed Principle (OCP)** with its switch statement:
```java
switch (p.provider) {
    case "CARD": return "Charged card: " + p.amount;
    case "UPI":  return "Paid via UPI: " + p.amount;
    case "WALLET": return "Wallet debit: " + p.amount;
    default: throw new RuntimeException("No provider");
}
```

Adding new payment methods meant modifying the switch statement every time.

**Solution**: I implemented the Strategy pattern for payment processing:

1. **`PaymentProcessor`** interface - Defines payment processing contract
2. **Concrete processors**:
   - `CardPaymentProcessor` - Handles card payments
   - `UPIPaymentProcessor` - Handles UPI transactions
   - `WalletPaymentProcessor` - Handles wallet payments
3. **`Payment`** class now uses composition with a processor
4. **`PaymentService`** simply delegates to the payment

**Benefits**:
- **Extensible**: Add new payment methods (CryptoProcessor, BankTransferProcessor) without changing existing code
- **Maintainable**: Each payment type has its own class with focused logic
- **Testable**: Can easily mock payment processors for testing
- **Flexible**: Can implement complex payment logic per processor

**Key Changes**:
- Created strategy interface and concrete implementations
- Refactored `Payment` to use composition instead of string provider
- Each processor handles its own message formatting and logic
- Eliminated switch statement completely

**Real-world Extension**: Want to add Apple Pay? Just create `ApplePayProcessor implements PaymentProcessor` with its specific integration logic - no modifications to existing payment flow needed!
