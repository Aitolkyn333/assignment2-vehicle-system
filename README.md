# Vehicle Management System

## Project Overview

The Vehicle Management System is a Java application that manages different types of vehicles and their assigned drivers. The program creates cars, motorcycles and trucks, displays their information and simulates starting and stopping their engines.

The project demonstrates several object-oriented programming concepts:

- **Inheritance** allows vehicle subclasses to reuse common fields and methods.
- **Abstraction** defines common engine operations through abstract methods.
- **Composition and aggregation** are explored through the relationship between vehicles and drivers. Each vehicle stores a reference to a driver, and the same driver can be assigned to multiple vehicles.
- **Polymorphism** allows different vehicle types to be stored and processed in a single array.

## Class Hierarchy

| Class | Description |
|-------|-------------|
| Vehicle | Abstract superclass containing common vehicle properties and methods. |
| Car | Extends Vehicle and adds the number of doors and fuel type. |
| Motorcycle | Extends Vehicle and specifies whether it has a sidecar. |
| Truck | Extends Vehicle and adds load capacity and the number of axles. |
| Driver | Stores the driver's name and license number. |
| Main | Creates objects, assigns drivers and processes the vehicle array. |

### Inheritance and Method Overriding

The `Vehicle` class contains two common fields, `brand` and `year`, and a reference to a `Driver` object.

Each subclass uses `super(brand, year)` to initialize the inherited fields and overrides two abstract methods:

- `startEngine()` – starts the engine of a specific vehicle type.
- `stopEngine()` – stops the engine of a specific vehicle type.

The `displayInfo()` method is inherited by all subclasses and displays the vehicle's brand and year.

The `setDriver()` and `getDriver()` methods manage the relationship between vehicles and drivers. Driver information is displayed using `displayDriverInfo()`.

### Access Modifiers

- `private` restricts direct access to driver information and subclass-specific fields.
- `protected` allows subclasses to access the inherited brand and year fields.
- `public` allows constructors and methods to be accessed from other classes.

## How to Compile and Run

Make sure the Java Development Kit (JDK) is installed.

Open a terminal in the project directory and run the following commands:

```bash
cd src
javac *.java
java Main
```

Alternatively, open the project in IntelliJ IDEA and run `Main.java`.

## Screenshots

![Program Output](docs/screenshots/output.png)

## Reflection

Inheritance helped me avoid repeating the same fields and methods in each vehicle class. For example, I only needed to declare brand and year once in the Vehicle class. Method overriding allowed me to implement different engine operations for each vehicle type and call them using a single loop.

One of the challenges was understanding the difference between protected and default access modifiers. Since all my classes are in the same package, both access levels would allow access to the common fields. However, protected also supports access through inheritance across different packages, while default access is limited to the same package. This helped me understand how to choose appropriate access modifiers when designing classes.