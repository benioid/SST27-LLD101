# Exercise ex03

How to run:
```bash
cd src
javac Demo03.java
java Demo03
```

Tasks:
- Identify the SOLID violation(s)
- Refactor to comply with all SOLID principles
- Keep behavior; add a tiny demo/test

## Solution

**Problem**: The `ShippingCostCalculator` was violating the **Open-Closed Principle (OCP)** with its if-else chain:
```java
if ("STANDARD".equals(s.type)) return 50 + 5*s.weightKg;
if ("EXPRESS".equals(s.type))  return 80 + 8*s.weightKg;
if ("OVERNIGHT".equals(s.type))return 120 + 10*s.weightKg;
```

Adding new shipping methods required modifying the calculator class directly.

**Solution**: I applied the Strategy pattern to make shipping cost calculation extensible:

1. **`ShippingStrategy`** interface - Defines cost calculation contract
2. **Concrete strategies**:
   - `StandardShipping` - $50 base + $5/kg
   - `ExpressShipping` - $80 base + $8/kg  
   - `OvernightShipping` - $120 base + $10/kg
3. **`Shipment`** now holds a strategy and calculates its own cost
4. **`ShippingCostCalculator`** delegates to the shipment

**Benefits**:
- **Extensible**: Add new shipping methods (PriorityShipping, SameDayShipping) without touching existing code
- **Flexible**: Can mix and match different pricing strategies
- **Testable**: Each strategy can be unit tested in isolation
- **Clean**: No more if-else chains or switch statements

**Key Changes**:
- Created strategy interface and implementations
- Moved cost calculation logic into individual strategy classes
- Modified `Shipment` to use composition instead of string types
- `ShippingCostCalculator` now simply delegates to the shipment

**Example Extension**: Need international shipping? Just create `InternationalShipping implements ShippingStrategy` - zero changes to existing code!
