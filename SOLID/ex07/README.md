# Exercise ex07

How to run:
```bash
cd src
javac Demo07.java
java Demo07
```

Tasks:
- Identify the SOLID violation(s)
- Refactor to comply with all SOLID principles
- Keep behavior; add a tiny demo/test

## Solution

**Problem**: The `Machine` interface was violating the **Interface Segregation Principle (ISP)** by bundling all office machine functionality into one fat interface:

```java
interface Machine {
    void print(String text);
    void scan(String dstPath);
    void fax(String number);
}
```

This forced `BasicPrinter` to implement scanning and faxing with `UnsupportedOperationException`, which is a code smell.

**Solution**: I segregated the interface into focused, single-responsibility interfaces:

1. **`Printer`** - Just printing functionality
2. **`Scanner`** - Just scanning functionality  
3. **`FaxMachine`** - Just fax functionality
4. **Concrete implementations**:
   - `BasicPrinter` implements only `Printer`
   - `AllInOneMachine` implements all three interfaces

**Benefits**:
- **No fake implementations**: BasicPrinter doesn't need UnsupportedOperationException
- **Clear contracts**: Each interface represents one coherent capability
- **Flexible composition**: Devices can implement any combination of interfaces
- **Better testing**: Can mock individual capabilities independently

**Key Changes**:
- Split the fat `Machine` interface into three focused interfaces
- `BasicPrinter` now only implements `Printer` (no exceptions needed!)
- Created `AllInOneMachine` that implements all interfaces for full-featured devices
- Updated demo to show both simple and complex device usage

**Real-world Examples**:
- **Java Collections**: List, Set, Map are separate interfaces
- **Hardware**: USB-C ports can do power, data, video - each is a separate capability
- **REST APIs**: Different endpoints for different resources

**Design Principle**: Many client-specific interfaces are better than one general-purpose interface. Let clients depend only on what they actually need!
