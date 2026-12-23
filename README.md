# Vehicle Management System

Assignment 2: Object-Oriented Programming, Inheritance and Abstraction (Java).

## A. Project Overview

This project is a simple Vehicle Management System written in Java. It models different kinds of vehicles (a car, a motorcycle and a truck) and the drivers who operate them. The program creates several vehicles, assigns drivers to them, stores all vehicles in one array and processes them in a loop.

The project demonstrates three main OOP ideas:

- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend the abstract class `Vehicle` and reuse its fields and methods.
- **Abstraction:** `Vehicle` is an abstract class. It declares the abstract methods `startEngine()` and `stopEngine()`, so every subclass must provide its own version.
- **Aggregation and association:** each `Vehicle` holds a reference to a `Driver`. The same `Driver` object can be assigned to several vehicles (in `Main`, Ali drives both the car and the motorcycle).

## B. Class Hierarchy

```
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck

Driver  (associated with Vehicle)
```

### Superclass: Vehicle

- Fields: `brand` (String, `protected`), `year` (int, `protected`), `driver` (Driver, `private`).
- Constructor: `Vehicle(String brand, int year)`.
- Abstract methods: `startEngine()` and `stopEngine()`.
- Concrete methods: `displayInfo()` prints the brand and year, `setDriver(Driver)` assigns a driver, and `displayDriver()` prints the driver information. If no driver is assigned, it prints "No driver assigned" instead of failing (null check).

### Subclasses

| Class | Additional fields | Constructor |
|---|---|---|
| `Car` | `doors` (int), `fuelType` (String) | `Car(brand, year, doors, fuelType)` |
| `Motorcycle` | `hasSidecar` (boolean) | `Motorcycle(brand, year, hasSidecar)` |
| `Truck` | `capacity` (double), `numAxles` (int) | `Truck(brand, year, capacity, numAxles)` |

Every subclass constructor calls `super(brand, year)` first, so the common fields are initialized in `Vehicle`.

### Overridden methods

`Car`, `Motorcycle` and `Truck` each override `startEngine()` and `stopEngine()` with `@Override`. The methods print a message that names the vehicle type, for example "The Toyota car engine is started" or "The Volvo truck engine is stopped".

### Driver

`Driver` has two private fields, `name` and `licenseNumber`, a constructor, and the method `displayDriverInfo()`.

### Access modifiers

- `private`: fields of the subclasses, the `driver` field in `Vehicle` and the fields of `Driver` (encapsulation).
- `protected`: `brand` and `year` in `Vehicle`, so subclasses can use them directly (for example, in `startEngine()`).
- default (no modifier): the method `setDriver()` in `Vehicle`, which is visible only inside the same package.
- `public`: constructors, `startEngine()`, `stopEngine()`, `displayInfo()`, `displayDriver()` and `displayDriverInfo()`.

## C. How to Compile and Run

From the project folder:

```
cd src
javac *.java
java Main
```

The program can also be run directly in IntelliJ IDEA by running the `main` method of the `Main` class.

## D. Screenshots

Program output showing the vehicles and their drivers:

![Program output](docs/screenshots/output.png)

## E. Reflection

Inheritance simplified the design a lot. The shared data and behavior (brand, year, `displayInfo()` and the driver logic) are written only once in `Vehicle`, and the three subclasses add only what is specific to them. Because all of them are `Vehicle` objects, I could store a car, a motorcycle and a truck in one `Vehicle[]` array and process them with a single loop.

Method overriding let each class customize its behavior. In the loop, I call `startEngine()` on a `Vehicle` variable, and Java automatically runs the version from `Car`, `Motorcycle` or `Truck`. The abstract methods also guarantee that every new vehicle type must implement them, otherwise the code does not compile. The main challenges were understanding why a subclass shows an error until it implements all abstract methods, and why every subclass constructor must call `super(brand, year)`. It was also confusing to decide where to use `protected` and where to use default access. I kept the `driver` field `private` and created `setDriver()` with default access, so the field cannot be changed from outside the package.