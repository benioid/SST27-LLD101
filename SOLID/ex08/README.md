# Exercise ex08

How to run:
```bash
cd src
javac Demo08.java
java Demo08
```

Tasks:
- Identify the SOLID violation(s)
- Refactor to comply with all SOLID principles
- Keep behavior; add a tiny demo/test

## Solution

**Problem**: The `Vehicle` interface was violating both **Interface Segregation Principle (ISP)** and conceptually the **Dependency Inversion Principle (DIP)** by creating a monolithic interface:

```java
public interface Vehicle {
    void startEngine();  // Not all vehicles have engines!
    void pedal(int effort);  // Not all vehicles are pedaled!
    void recharge(int kWh);  // Not all vehicles are electric!
}
```

This forced `Bicycle` to throw `UnsupportedOperationException` for engine and recharge methods.

**Solution**: I applied ISP by creating focused interfaces for different vehicle capabilities:

1. **`Engine`** interface - For vehicles with engines
2. **`Pedal`** interface - For human-powered vehicles
3. **`Rechargeable`** interface - For electric vehicles
4. **Concrete implementations**:
   - `Bicycle` implements only `Pedal`
   - `Car` implements only `Engine`
   - `ElectricCar` implements both `Engine` and `Rechargeable`

**Benefits**:
- **No fake implementations**: No more UnsupportedOperationExceptions
- **Flexible composition**: Vehicles can have any combination of capabilities
- **Realistic modeling**: Matches real-world vehicle characteristics
- **Extensible**: Easy to add new capabilities (Solar, Hybrid, etc.)

**Key Changes**:
- Split the monolithic Vehicle interface into capability-specific interfaces
- Each vehicle type implements only the interfaces that make sense for it
- Removed the original `Vehicle` interface entirely
- Created realistic vehicle implementations with appropriate behaviors

**Real-world Application**: This mirrors how modern vehicles actually work:
- **Hybrid cars**: Implement both Engine and Electric interfaces
- **E-bikes**: Could implement both Pedal and Rechargeable
- **Motorcycles**: Just Engine interface
- **Scooters**: Just Pedal interface

**Design Insight**: Don't try to force all related classes into one interface. Instead, think about capabilities and let classes implement the combinations that make sense for them!
