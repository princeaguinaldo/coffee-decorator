# Brewtiful Coffee Shop: Decorator Pattern

A Java implementation of the Decorator design pattern for the "Customizing Coffee Orders" lab seatwork. The system calculates the cost and lists the ingredients of customized coffee orders, allowing any combination of additions on top of a basic coffee.

## Project Structure

| File | Role |
|------|------|
| `Coffee.java` | Component interface with `getDescription()` and `getCost()` |
| `BlackCoffee.java` | Concrete component; returns "Black Coffee" at ₱100.00 |
| `CoffeeDecorator.java` | Abstract decorator; implements `Coffee` and holds the wrapped `Coffee` object |
| `Milk.java` | Concrete decorator; adds ", Milk" and ₱25.00 |
| `CaramelSyrup.java` | Concrete decorator; adds ", Caramel Syrup" and ₱40.00 |
| `Main.java` | Demo that builds and prints several orders |

## How It Works

Every item, whether the base coffee or an addition, implements the `Coffee` interface. A decorator wraps another `Coffee`, calls the wrapped object's method first, and then adds its own description and cost. Because decorators are themselves `Coffee` objects, they can wrap each other in any order and any number of times.

```java
Coffee order = new CaramelSyrup(new Milk(new BlackCoffee()));
order.getDescription(); // "Black Coffee, Milk, Caramel Syrup"
order.getCost();        // 165.00
```

## How to Compile and Run

Place all files in the same folder, then run:

```
javac *.java
java Main
```

## Expected Output

```
Black Coffee = ₱ 100.00
Black Coffee, Milk = ₱ 125.00
Black Coffee, Milk, Caramel Syrup = ₱ 165.00
Black Coffee, Caramel Syrup, Caramel Syrup = ₱ 180.00
```

If the peso sign shows up garbled in your terminal, compile with `javac -encoding UTF-8 *.java` and run with `java -Dfile.encoding=UTF-8 Main`.

## Adding a New Topping

1. Create a new class that extends `CoffeeDecorator`.
2. Override `getDescription()` to append the topping name to the wrapped coffee's description.
3. Override `getCost()` to add the topping's price to the wrapped coffee's cost.

No existing class needs to change, which is the main benefit of the pattern.
