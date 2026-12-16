# Student Information Form

A desktop graphical user interface (GUI) application built in Java using **Swing** and **AWT** event handling to capture, validate, display, and clear basic student details.

## Features

- **Input Fields:** Collects **First Name**, **Last Name**, and **Student ID** using `JTextField` components.
- **Input Validation:** Checks that all fields are non-empty upon submission and displays a warning dialog (`JOptionPane.WARNING_MESSAGE`) if any field is blank.
- **Information Preview:** Displays entered student details in a formatted confirmation popup (`JOptionPane.INFORMATION_MESSAGE`).
- **Clear Action:** Resets all text fields to empty strings when **Clear** is clicked.

## Prerequisites

- **Java Development Kit (JDK)** (Java 8 or newer recommended)
- A terminal/command prompt or a Java IDE (such as VS Code, NetBeans, or Eclipse)

## How to Run

### Using the Command Line

1. Save the source code as `StudentInformationForm.java`.
2. Open a terminal in the file's directory and compile:
   ```bash
   javac StudentInformationForm.java
