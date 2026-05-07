# Software Testing Project 1 - Advanced Calculator

## Overview
This project is a Java-based implementation of a basic and advanced calculator, developed as part of the **Software Testing and Quality** course at the **Faculty of Electrical Engineering (ETF), Banja Luka**
The primary focus of the project is demonstrating high-quality software development practices, including custom exception handling, comprehensive unit testing, and detailed documentation.

## Features
- **Basic Calculator**: Supports fundamental arithmetic operations: addition, subtraction, multiplication, and division.
- **Advanced Calculator**: Extends the basic functionality with:
    - Exponentiation (powers from 0 to 9).
    - Factorial calculations (for values in range [0, 10]).
    - Number characteristic checks (Armstrong and Perfect numbers).
- **Custom Exception Handling**: Includes specialized exceptions for division by zero, unsupported operations, and values out of defined ranges.

## Requirements & Tech Stack
- **Language**: Java 
- **Build Tool**: Maven
- **Testing Framework**: JUnit 5 
- **Assertion Library**: Hamcrest 
- **Documentation**: Javadoc (Standard Doclet) 

## Project Structure
The project follows a standard Maven directory structure:
- `src/main/java`: Contains the core logic and exception classes.
- `src/test/java`: Contains the test suites, separated from the main logic.
- `documentation/`: Generated Javadoc HTML files.

## Testing Strategy
- **Unit Testing**: All methods and constructors are covered by JUnit 5 tests.
- **Parameterized Tests**: Used extensively to validate multiple scenarios and edge cases with varying input data[cite: 22].
- **Hamcrest Matchers**: Applied for readable and flexible assertions.
- **Code Coverage**: The project aims for 100% test coverage for all tested methods.
- **Mutation Testing**: Implementation verified against mutation testing to ensure test suite robustness.

## Documentation
]All classes and methods are documented in **English** using Javadoc. To generate or update the documentation, use the following command in IntelliJ IDEA:
`Tools -> Generate JavaDoc...`

## License
This project is for educational purposes as part of the university curriculum.
