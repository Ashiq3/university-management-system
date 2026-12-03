# University Management System

A console-based **University Management System** written in Java. It models the
three kinds of people in a university — **students**, **teachers** and **staff** —
and lets you record their details, compute results/fees/salaries, and print a
summary, all from the terminal.

## Features

- **Student** — capture name, ID and CGPA; show results, tuition waiver,
  suggested mark range and the remaining due fees.
- **Teacher** — implements `Person` and `Employee`; shows contact details and
  derives the position (Instructor → Registrar) from the salary.
- **Staff** — capture salary, age and bonus; derive the position
  (Cleaner → Cashier) and experience level, and compute total pay.

## Requirements

- JDK 21+
- Maven 3.9+ (only to build; not needed to run the packaged jar)

## Build

```bash
mvn clean package
```

This produces `target/university-management-system.jar`.

## Run

```bash
mvn clean package
java -jar target/university-management-system.jar
```

Or run directly from source:

```bash
mvn compile exec:java -Dexec.mainClass="university.University"
```

## Project structure

```
.
├── pom.xml
├── README.md
└── src
    └── main
        └── java
            └── university
                ├── University.java   # entry point (main)
                ├── Person.java       # interface
                ├── Employee.java     # interface
                ├── Student.java      # student + fees/result logic
                ├── Teacher.java      # implements Person, Employee
                └── Staff.java        # staff salary/experience logic
```

## Notes

The program is interactive and reads from standard input (`Scanner`), so run it
in a terminal and follow the on-screen prompts.