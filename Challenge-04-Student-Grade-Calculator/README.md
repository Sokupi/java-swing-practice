# Student Grade Calculator (Java Swing)

A desktop GUI application built with **Java Swing** that calculates a student's weighted final grade from Quiz, Assignment, and Examination scores and displays the corresponding remark.

## Features
- Calculates weighted final grade using:
  - **Quizzes:** 30%
  - **Assignments:** 20%
  - **Examination:** 50%
- Assigns remarks based on the final grade:
  - **90–100:** Excellent
  - **80–89:** Very Good
  - **75–79:** Passed
  - **Below 75:** Failed
- Validates inputs for empty fields, non-numeric values, and scores outside `0–100`.
- Displays results formatted to two decimal places in read-only fields.
- Includes a **Clear** button with a confirmation dialog (`JOptionPane.showConfirmDialog`).

## Formula
$$\text{FinalGrade} = (\text{Quiz} \times 0.30) + (\text{Assignment} \times 0.20) + (\text{Exam} \times 0.50)$$

## How to Run
1. Make sure you have a Java Development Kit (JDK) installed.
2. Compile and run `StudentGradeCalculator.java`:
   ```bash
   javac StudentGradeCalculator.java
   java StudentGradeCalculator
   ```

## Practice Notes & Next Steps
- Built as a single-class Swing practice exercise using `JFrame`, `JLabel`, `JTextField`, `JButton`, `JOptionPane`, and `ActionListener`.
- Future improvements: refactor repeated validation/UI setup into helper methods and experiment with layout managers (`BorderLayout`, `GridLayout`, `FlowLayout`).
