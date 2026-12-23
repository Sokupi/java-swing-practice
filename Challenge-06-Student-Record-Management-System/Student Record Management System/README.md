# Student Record Management System

A desktop Java Swing application for creating, viewing, updating, deleting, and searching student records in an interactive table.

## Status
**In-Memory CRUD & Live Search Implemented** — Form validation, duplicate-ID checks, row selection syncing, `TableRowSorter` filtering, and EDT startup are in place. Persistence is still not implemented (records reset on exit).

### Implemented
- **EDT-safe Swing entry point:** Wraps UI initialization in `SwingUtilities.invokeLater(...)` inside `StudentRecordManagementSystem.java`.
- **Split-pane layout:** `BorderLayout` main frame with a header label and a two-column `GridLayout` workspace.
- **Form panel (`GridBagLayout`):** Inputs for `ID`, `First Name`, `Last Name`, `Sex` (`ButtonGroup` radio buttons: `Male`, `Female`, `Prefer not say`), `Phone`, and a wrapped `JTextArea` inside a `JScrollPane` for `Address`.
- **CRUD actions & validation:**
  - `Add`: Validates required fields (`ID`, `First Name`, `Last Name`, `Sex`), enforces case-insensitive unique IDs, and appends rows to `DefaultTableModel`.
  - `Edit`: Requires a selected row, maps view-to-model indices (`convertRowIndexToModel`), validates inputs, prevents duplicate IDs against other rows, and updates the record.
  - `Remove`: Prompts for confirmation via `JOptionPane` before deleting the selected row.
- **Live search & non-editable table:** `JTable` with `isCellEditable(...)` disabled (updates go through the form), automatic form population on row selection, and real-time case-insensitive filtering via `DocumentListener` + `TableRowSorter` + `Pattern.quote(...)`.

### Next Steps
- [ ] Optional copy polish: decide whether to keep `"Prefer not say"` or change to `"Prefer not to say"` (note: update `getSelectedSex()` / `setSelectedSex()` together if changed).
- [ ] Add input format checks (e.g., phone digits/length and clearer focus handling on validation errors).
- [ ] Add a clear/reset form button for canceling an edit without mutating a row.
- [ ] Connect a persistence layer (CSV/JSON export/import or JDBC/SQL repository).

## Run Locally
Requires JDK 8+ (tested with standard Swing/AWT APIs).

```bash
javac StudentRecordManagementSystem.java
java StudentRecordManagementSystem
