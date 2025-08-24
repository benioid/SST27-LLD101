# Exercise ex02

How to run:
```bash
cd src
javac Demo02.java
java Demo02
```

Tasks:
- Identify the SOLID violation(s)
- Refactor to comply with all SOLID principles
- Keep behavior; add a tiny demo/test

## Solution

**Problem**: The `Player` class was violating the **Open-Closed Principle (OCP)** because it was tightly coupled to specific implementations:
- Hard-coded frame decoding logic
- Fixed UI rendering approach
- Specific caching mechanism

Adding new decoding formats, UI styles, or caching strategies would require modifying the `Player` class directly.

**Solution**: I applied the Strategy pattern by creating interfaces for each responsibility:

1. **`Decoder`** interface - Abstracts frame decoding logic
   - `BasicDecoder` - Current implementation
2. **`UIRenderer`** interface - Handles UI presentation
   - `ConsoleUIRenderer` - Console-based rendering
3. **`FrameCache`** interface - Manages frame caching
   - `SimpleFrameCache` - In-memory caching

The `Player` class now accepts these interfaces as constructor dependencies.

**Benefits**:
- **Extensible**: Can easily add new decoders (H264Decoder, MP4Decoder) without touching Player
- **Flexible**: Different UI renderers (WebUIRenderer, MobileUIRenderer) can be plugged in
- **Testable**: Can inject mock implementations for testing
- **Maintainable**: Each component has a focused responsibility

**Key Changes**:
- Created strategy interfaces for each varying behavior
- Implemented concrete strategies for current functionality  
- Modified `Player` to accept strategy dependencies
- Updated demo to show how components are wired together

**Example Extension**: To add video format support, just create `MP4Decoder implements Decoder` - no changes to Player needed!
