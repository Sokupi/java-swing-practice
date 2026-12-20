# Student Registration Form

A desktop GUI application built with **Java Swing** that collects student registration details, validates user input, and displays a formatted summary dialog.

## Features
- **Form Fields:** Full Name, Email, Course (`JComboBox`), Year Level (`JComboBox`), Gender (`JRadioButton` with `ButtonGroup`), and Interests (`JCheckBox`).
- **Validation:** Checks for empty fields and restricts names to letters and spaces.
- **Actions:**
  - **Submit:** Renders an HTML-formatted summary card inside a `JOptionPane` (with HTML escaping for safe display).
  - **Clear:** Resets text fields, combo boxes, radio buttons, and checkboxes.

## Project Structure
```text
Student Registration Form/
├── src/
│   └── StudentRegistrationForm.java
├── bin/
├── lib/
└── README.md