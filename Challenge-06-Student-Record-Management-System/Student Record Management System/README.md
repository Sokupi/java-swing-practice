# Student Record Management System

A desktop Java Swing prototype for managing student records, currently at the UI layout stage.

## Status
**WIP — Layout & Components Only** (event listeners, validation, search filtering, and persistence are not implemented yet).

### Implemented
- Main `JFrame` shell with `BorderLayout` header and split `GridLayout` workspace.
- Form panel (`GridBagLayout`) with inputs for ID, First Name, Last Name, Sex (`ButtonGroup` radio buttons), Phone, Address (`JTextArea` in `JScrollPane`), and action buttons (`Remove`, `Edit`, `Add`).
- Table panel (`BorderLayout`) with a search bar (`txtSearch`) and a `DefaultTableModel`-backed `JTable`.

### Next Steps
- [ ] Fix minor label typos (`"IH:"` -> `"ID:"`, `"Prefer not say"` -> `"Prefer not to say"`).
- [ ] Wire `Add`, `Edit`, and `Remove` action listeners and form validation.
- [ ] Implement live table filtering from the search field.
- [ ] Connect a persistence layer (CSV/JSON, JDBC/SQL, or service class).
- [ ] Wrap Swing startup in `SwingUtilities.invokeLater(...)`.

## Run Locally
```bash
javac StudentRecordManagementSystem.java
java StudentRecordManagementSystem