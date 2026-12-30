import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Saves and loads student records as UTF-8 pipe-delimited text files.
 */
public class StudentRecordSaver {

    /**
     * Writes rows of student data to a UTF-8 file, replacing any existing file.
     *
     * @param target file path to write to
     * @param rows   list of rows, where each row is an array of column values
     * @throws IOException if the file cannot be opened or written
     */
    public static void save(Path target, List<String[]> rows) throws IOException {
        // Auto-close the writer once all rows are written
        try (BufferedWriter writer = Files.newBufferedWriter(target, StandardCharsets.UTF_8)) {
            for (String[] row : rows) {
                StringBuilder line = new StringBuilder();
                for (int col = 0; col < row.length; col++) {
                    // Separate columns with a pipe after the first field
                    if (col > 0) {
                        line.append('|');
                    }
                    String cell = row[col] == null ? "" : row[col];
                    line.append(escapeField(cell));
                }
                writer.write(line.toString());
                writer.newLine();
            }
        }
    }

    /**
     * Reads pipe-delimited student records back into rows and columns.
     *
     * @param source UTF-8 file to read
     * @return list of rows parsed from the file
     * @throws IOException if the file cannot be read or contains an invalid escape
     */
    public static List<String[]> load(Path source) throws IOException {
        List<String[]> rows = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(source, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            // Track line numbers so error messages point to the right spot
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                rows.add(parseLine(line, lineNumber));
            }
        }
        return rows;
    }

    /**
     * Escapes backslashes, pipes, and newlines so values don't break the file format.
     *
     * @param input raw field text
     * @return safe, escaped text
     */
    private static String escapeField(String input) {
        StringBuilder out = new StringBuilder(input.length());
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            switch (c) {
                case '\\' -> out.append("\\\\");
                case '|'  -> out.append("\\|");
                case '\n' -> out.append("\\n");
                case '\r' -> { /* drop CR to keep line endings consistent */ }
                default   -> out.append(c);
            }
        }
        return out.toString();
    }

    /**
     * Parses a single pipe-delimited line and unescapes supported sequences.
     *
     * @param line       raw line from the file
     * @param lineNumber 1-based line number for error reporting
     * @return parsed column values for the row
     * @throws IOException if the line contains an unsupported or incomplete escape
     */
    private static String[] parseLine(String line, int lineNumber) throws IOException {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        // True when the previous character was an unescaped backslash
        boolean escaping = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (escaping) {
                switch (c) {
                    case '\\' -> current.append('\\');
                    case '|'  -> current.append('|');
                    case 'n'  -> current.append('\n');
                    default   -> throw new IOException(
                            "Invalid escape \\" + c + " on line " + lineNumber);
                }
                escaping = false;
            } else if (c == '\\') {
                escaping = true;
            } else if (c == '|') {
                // End of current column
                fields.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }

        // Reject a dangling backslash at the end of the line
        if (escaping) {
            throw new IOException("Trailing backslash on line " + lineNumber);
        }

        // Add the final column after the last pipe (or the whole line if there are none)
        fields.add(current.toString());
        return fields.toArray(new String[0]);
    }
}