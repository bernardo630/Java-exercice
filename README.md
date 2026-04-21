# Functional Calculator (Java)

This project is a small command-line calculator built with a functional programming approach in Java. Instead of relying on long chains of conditionals, operations are treated as first-class citizens and stored as functions, making the behavior easy to extend and reason about.

## What makes it different

The core idea is simple: operations are not hardcoded into control flow. They live in maps.

* Binary operations (`+`, `-`, `*`, `/`, `^`) are represented as `BiFunction<Double, Double, Double>`
* Unary operations (`sqrt`, `sin`, `cos`, `tan`) are represented as `Function<Double, Double>`

Because of this, adding a new operation is just a matter of inserting a new entry into the appropriate map. No structural changes required.

## How it works

At runtime, the program:

1. Prompts the user for an operation
2. Checks whether it belongs to the binary or unary set
3. Requests the required number of operands
4. Executes the function associated with the operation
5. Prints the result

If the operation is not recognized, it simply reports it as invalid and continues.

There is no expression parsing, no precedence rules, and no hidden magic—just direct function execution based on user input.

## Running the project

Make sure you have Java installed (version 8 or higher is enough).

Compile:

```
javac App.java
```

Run:

```
java App
```

## Example session

```
Operação: +
Primeiro número: 5
Segundo número: 3
Resultado: 8.0

Operação: sqrt
Número: 16
Resultado: 4.0
```

## Notes and limitations

* Division by zero is not handled explicitly
* Trigonometric functions use radians
* Input validation is minimal (invalid numeric input will throw an exception)
* No support for chained expressions like `2 + 3 * 4`

## Extending the calculator

To add a new operation, you only need to update one of the maps.

Example: adding absolute value

```
"abs", Math::abs
```

Or a new binary operation:

```
"%", (a, b) -> a % b
```

No additional branching logic is required.

## Why this approach

This structure favors clarity over completeness. It demonstrates how Java’s functional interfaces can be used to decouple behavior from control flow, resulting in code that is compact but still flexible.

It’s not meant to replace a full-featured calculator. It’s a small exercise in thinking differently about how operations are modeled.
