# Exercise ex06

How to run:
```bash
cd src
javac Demo06.java
java Demo06
```

Tasks:
- Identify the SOLID violation(s)
- Refactor to comply with all SOLID principles
- Keep behavior; add a tiny demo/test

## Solution

**Problem**: The `Bird` class was violating the **Interface Segregation Principle (ISP)** by forcing all birds to implement a `fly()` method:

```java
public class Penguin extends Bird {
    @Override void fly(){
         throw new UnsupportedOperationException("Can't fly"); 
    }
}
```

This is the classic "fat interface" problem - not all birds can fly, so why should they all be forced to implement flying behavior?

**Solution**: I segregated the interface into focused, cohesive contracts:

1. **`Bird`** (abstract class) - Common bird behaviors like making sounds
2. **`Flyable`** interface - Specifically for birds that can fly
3. **Separate implementations**:
   - `FlyingBird` - Extends Bird AND implements Flyable
   - `Penguin` - Extends Bird but doesn't implement Flyable (adds swimming instead)
4. **`Aviary`** has separate methods for flying birds vs. general birds

**Benefits**:
- **No forced implementations**: Penguins don't need to throw exceptions for flying
- **Type safety**: Can't accidentally try to fly a penguin
- **Clear contracts**: Flyable interface makes capabilities explicit
- **Extensible**: Easy to add other capabilities (Swimmable, Climbing, etc.)

**Key Changes**:
- Split bird capabilities into appropriate interfaces
- Created `Flyable` for flying-specific behavior
- Made `Bird` abstract with common behaviors like `makeSound()`
- Updated `Aviary` to handle both flying and non-flying birds appropriately
- Added penguin-specific behavior like `swim()`

**Real-world Application**: This pattern is everywhere - think USB interfaces (some devices can charge, some can transfer data, some do both). Each capability gets its own interface!

**Design Principle**: Clients shouldn't be forced to depend on interfaces they don't use. Keep interfaces small and focused!
