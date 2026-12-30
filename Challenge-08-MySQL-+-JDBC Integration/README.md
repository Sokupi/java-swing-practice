# Challenge 07: Save and Load Student Records

A Java Swing desktop application for managing student records with automatic UTF-8 flat-file persistence.

## Features
- Add, edit, remove, and search student records (filtering uses `TableRowSorter` without mutating the model).
- Case-insensitive duplicate ID checks and required-field validation.
- Automatic load on startup (if `students.txt` exists) and automatic save after Add, Edit, and Remove.
- Escaped pipe-delimited serialization so `|`, `\`, and multi-line addresses survive round-trips.

## Data Format (`students.txt`)
Records are stored one per line as UTF-8 pipe-delimited fields:

`Id|First Name|Last Name|Sex|Phone|Address`

Escape sequences used by `StudentRecordSaver`:
- `\\` -> literal `\`
- `\|` -> literal `|`
- `\n` -> newline inside a field (e.g., multi-line `Address`)
- `\r` -> stripped during serialization for consistent line endings

Example:
`2026-001|Ada|Lovelace|Female|09170000000|Unit 4B\| Block 2\nMakati City`

## Project Structure
- `src/StudentRecordManagementSystem.java` - Swing UI, CRUD listeners, and table/file sync
- `src/StudentRecordSaver.java` - UTF-8 writer, reader, escaper, and state-machine parser
- `students.txt` - Backing data file (created/updated at runtime)
- `bin/` - Compiled `.class` outputs
- `.vscode/` - Editor configuration

## Compile and Run
Run from the project root so `Path.of("students.txt")` points to the expected file:

```bash
javac -d bin src/*.java
java -cp bin StudentRecordManagementSystem