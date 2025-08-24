# Exercise ex05

How to run:
```bash
cd src
javac Demo05.java
java Demo05
```

Tasks:
- Identify the SOLID violation(s)
- Refactor to comply with all SOLID principles
- Keep behavior; add a tiny demo/test

## Solution

**Problem**: The classic Rectangle-Square inheritance was violating the **Liskov Substitution Principle (LSP)**:

```java
public class Square extends Rectangle {
    @Override void setWidth(int w){ this.w = this.h = w; }
    @Override void setHeight(int h){ this.w = this.h = h; }
}
```

The issue: `Square` couldn't be substituted for `Rectangle` because it changed the expected behavior. When you set width=5 and height=4 on a Rectangle, you expect area=20. But a Square would give area=16 (4×4), breaking client expectations.

**Solution**: I created a proper abstraction using the **Shape** interface:

1. **`Shape`** interface - Common contract for all shapes
2. **`Rectangle`** - Implements Shape with independent width/height
3. **`Square`** - Implements Shape with a single side dimension
4. **No inheritance relationship** between Rectangle and Square

**Why this works**:
- Both shapes implement the same interface but with appropriate behavior
- Rectangle has `setWidth()` and `setHeight()` methods
- Square has `setSide()` method that makes sense for its geometry
- No more violated expectations when substituting objects

**Benefits**:
- **Correct behavior**: Each shape behaves according to its mathematical definition
- **Type safety**: Can't accidentally treat a Square as a Rectangle
- **Clear contracts**: Interface makes expectations explicit
- **Extensible**: Easy to add Triangle, Circle, etc.

**Key Changes**:
- Created `Shape` interface with `area()` method
- Made Rectangle and Square independent classes implementing Shape
- Added appropriate methods for each shape (setWidth/setHeight vs setSide)
- Updated demo to show proper usage of each shape type

**Lesson**: Inheritance should represent "is-a" relationships that preserve behavior, not just structural similarity. A square might be a rectangle mathematically, but in code, they have different behavioral contracts!
