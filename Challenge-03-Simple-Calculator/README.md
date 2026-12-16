# Simple Calculator (Java Swing)

A desktop calculator built with Java Swing that takes two numeric inputs and performs basic arithmetic operations (`+`, `-`, `*`, `/`).

## Features

- **Basic Arithmetic:** Addition (`+`), subtraction (`-`), multiplication (`*`), and division (`/`).
- **Empty Field Validation:** Alerts the user if either input field is left blank or contains only spaces.
- **Invalid Input Handling:** Catches non-numeric text (such as letters) using `try-catch` and `NumberFormatException` without crashing.
- **Division by Zero Guard:** Prevents dividing by `0` and displays an error dialog instead of showing `Infinity`.

## Tech Stack

- **Language:** Java
- **GUI & Events:** `javax.swing`, `java.awt.event.ActionListener`

## How to Run

1. Open a terminal in the folder containing `SimpleCalculator.java`.
2. Compile the source file:
   ```bash
   javac SimpleCalculator.java
