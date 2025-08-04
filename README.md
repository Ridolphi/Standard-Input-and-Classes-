# Enterprise Java Development 1.06

This project demonstrates object-oriented programming concepts in Java, specifically inheritance and validation, 
as part of an assignment for enterprise Java development.

## Project Overview

The solution implements:
1. An `Employee` class representing company employees
2. An `Intern` class that extends `Employee` with salary validation
3. A main program that creates employee objects and writes their details to a file

### Class Specifications

**Employee.java**
- Represents a company employee
- Properties: `name`, `email`, `age`, `salary`
- Includes appropriate getters and setters

**Intern.java**
- Extends the `Employee` class
- Enforces maximum salary limit of 20000
- Validates salary during object creation and updates
- Throws `IllegalArgumentException` for invalid salaries

**Main.java**
- Creates 10 employee objects (6 regular employees + 4 interns)
- Writes employee details to `employees.txt` file
- Demonstrates exception handling for invalid intern salary
