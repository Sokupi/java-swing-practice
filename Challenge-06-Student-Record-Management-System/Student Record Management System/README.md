# Student Record Management System

A desktop Java Swing prototype for managing student records. The core UI layout and form/table components are in place, and work is moving from layout polish into action wiring, validation, and regression testing.

## Status
**WIP — Layout & Components Complete; Wiring & QA In Progress** (core layout and `clearForm()` helper exist; event listeners, centralized validation, search filtering, persistence, and filtered-row QA checks are still being finalized).

### Implemented
- Main `JFrame` shell with `BorderLayout` header and split `GridLayout` workspace.
- Form panel (`GridBagLayout`) with inputs for ID, First Name, Last Name, Sex (`ButtonGroup` radio buttons), Phone, Address (`JTextArea` in `JScrollPane`), and action buttons (`Remove`, `Edit`, `Add`).
- Form reset helper (`clearForm()`) available for reuse.
- Table panel (`BorderLayout`) with a search bar (`txtSearch`) and a `DefaultTableModel`-backed `JTable`.

### Next Steps
- [ ] Fix minor label typos (`"IH:"` -> `"ID:"`, `"Prefer not say"` -> `"Prefer not to say"`).
- [ ] Add a `Clear` button wired to `clearForm()` so users can cancel an edit without adding or removing records.
- [ ] Extract required-field validation for the six form fields into a shared `boolean` helper method to avoid duplicating logic between `Add` and `Edit`.
- [ ] Confirm and document field optionality rules (currently `Phone` and `Address` allow blanks; add explicit phone validation before saving if required).
- [ ] Wire `Add`, `Edit`, and `Remove` action listeners and form validation.
- [ ] Implement live table filtering from the search field (`txtSearch`).
- [ ] Verify the filtered-row workflow: add three students, search for the second, edit their name, remove them, clear the search, and confirm the other two records are unchanged.
- [ ] Connect a persistence layer (CSV/JSON, JDBC/SQL, or service class).
- [ ] Wrap Swing startup in `SwingUtilities.invokeLater(...)`.

## Run Locally
```bash
javac StudentRecordManagementSystem.java
java StudentRecordManagementSystem