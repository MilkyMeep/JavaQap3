# Java Shapes Hierarchy with Scaling Interface

A Java application demonstrating object-oriented programming principles including inheritance, abstraction, interfaces, and polymorphism through a geometric shapes hierarchy.

## Project Structure

- **Scalable.java**: Interface defining scaling functionality
- **Shape.java**: Abstract superclass for all shapes
- **Circle.java**: Circle class extending Ellipse
- **Ellipse.java**: Ellipse class with major and minor axes
- **Triangle.java**: General triangle class with three sides
- **EquilateralTriangle.java**: Equilateral triangle subclass
- **Demo.java**: Test class demonstrating all functionality

## Features

- Abstract class `Shape` with common properties and methods
- Interface `Scalable` for uniform scaling across shapes
- Mathematical validation (triangle inequality, positive dimensions)
- Proper inheritance hierarchy
- Method overriding with `@Override` annotations
- Polymorphic behavior through interfaces

## OOP Concepts Demonstrated

1. **Inheritance**: `Circle → Ellipse → Shape`, `EquilateralTriangle → Triangle → Shape`
2. **Abstraction**: Abstract `Shape` class with abstract methods
3. **Interfaces**: `Scalable` interface for multiple inheritance-like behavior
4. **Encapsulation**: Private fields with public getters/setters
5. **Polymorphism**: Using `Shape` and `Scalable` references for different objects

## How to Compile and Run

### Method 1: Manual Compilation
```bash
# Compile all Java files
javac src/*.java

# Run the demo
java -cp src Demo