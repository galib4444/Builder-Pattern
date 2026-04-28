# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Java assignment implementing the **Builder design pattern**, hosted on Replit. No build tool (Maven/Gradle) — plain `javac` / `java` commands.

## Commands

```bash
# Compile all files
javac *.java

# Run the main program
java Main

# Run unit tests (if using a test file)
java TestRunner
```

## Assignment Requirements

- At least 3 classes demonstrating the Builder pattern
- One class per `.java` file
- 2 unit tests using `assert` that always return true or false (auto-runnable)
- 1 UML diagram (from the internet) with these class names inserted

## Architecture

The Builder pattern requires these roles:

| Role | Description |
|------|-------------|
| **Product** | The complex object being constructed (e.g., `House`, `Person`, `Car`) |
| **Builder** (interface) | Declares the step-by-step building methods |
| **ConcreteBuilder** | Implements the Builder interface, builds and returns the product |
| **Director** (optional) | Orchestrates the build steps in a specific order |

Typical call flow: `Director` → calls steps on `ConcreteBuilder` → returns assembled `Product`.

## Conventions

- Class names: `UpperCamelCase`
- Method and variable names: `lowerCamelCase`
- One class per `.java` file; filename must match class name exactly

## Unit Tests

Two tests required:
1. Assert that the built object has the expected property set (validates builder sets fields correctly)
2. Assert that a different configuration produces a different/expected result

Tests must use `assert` statements and be runnable non-interactively (no user input).
To enable assertions at runtime: `java -ea TestRunner`
