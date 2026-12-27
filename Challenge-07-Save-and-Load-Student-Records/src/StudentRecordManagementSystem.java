import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * A Swing-based desktop application for creating, viewing, updating, deleting,
 * and searching student records in an interactive table.
 *
 * <p>All UI updates are executed on the Event Dispatch Thread (EDT) to ensure
 * thread safety. Table filtering uses a {@link TableRowSorter} so searches do
 * not mutate the underlying {@link DefaultTableModel}.</p>
 */
public class StudentRecordManagementSystem {

    private static final Path DATA_FILE = Path.of("students.txt");

    // Form input fields shared across panel builders and listeners
    private static JTextField txtId;
    private static JTextField txtFirstName;
    private static JTextField txtLastName;
    private static JRadioButton rbtnMale;
    private static JRadioButton rbtnFemale;
    private static JRadioButton rbtnRatherNotSay;
    private static ButtonGroup grpSex;
    private static JTextField txtPhone;
    private static JTextArea txtAddress;

    /**
     * Application entry point. Initializes the main window, data model,
     * split-pane layout, and event listeners on the Event Dispatch Thread.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // WINDOW = Frame
            JFrame frame = new JFrame("Student Record Management System");
            frame.setSize(950, 550);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null); // Center on screen
            frame.setLayout(new BorderLayout(10, 10));

            // NORTH: Header title label
            JLabel lblTitle = new JLabel("Manage Students", SwingConstants.CENTER);
            lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
            lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));

            // CENTER: Two-column split container (left: form, right: searchable table)
            JPanel pnlMain = new JPanel(new GridLayout(1, 2, 20, 0));
            pnlMain.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

            // Initialize model and table first so form action listeners can reference them
            String[] columns = {
                "Id",
                "First Name",
                "Last Name",
                "Sex",
                "Phone",
                "Address"
            };
            DefaultTableModel mdlTable = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // Prevent inline cell edits; enforce updates through the form
                }
            };

            JTable tblStudent = new JTable(mdlTable);
            tblStudent.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

            JPanel pnlForm = createFormPanel(frame, mdlTable, tblStudent);
            JPanel pnlTable = createTablePanel(mdlTable, tblStudent);

            wireTableSelectionListener(tblStudent, mdlTable);
            loadSavedRecords(frame, mdlTable);

            pnlMain.add(pnlForm);
            pnlMain.add(pnlTable);

            frame.add(lblTitle, BorderLayout.NORTH);
            frame.add(pnlMain, BorderLayout.CENTER);
            frame.setVisible(true);
        });
    }

    /**
     * Loads previously saved records from {@link #DATA_FILE} into the table model.
     */
    private static void loadSavedRecords(JFrame parent, DefaultTableModel mdlTable) {
        if (!Files.exists(DATA_FILE)) {
            return;
        }
        try {
            List<String[]> rows = StudentRecordSaver.load(DATA_FILE);
            for (String[] row : rows) {
                if (row.length == 0 || (row.length == 1 && row[0].isEmpty())) {
                    continue;
                }
                Object[] modelRow = new Object[6];
                for (int i = 0; i < modelRow.length; i++) {
                    modelRow[i] = i < row.length ? row[i] : "";
                }
                mdlTable.addRow(modelRow);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                parent,
                "Could not load saved records: " + ex.getMessage(),
                "Load Error",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }

    /**
     * Persists all rows in the table model to {@link #DATA_FILE}.
     */
    private static void persistRecords(JFrame parent, DefaultTableModel mdlTable) {
        List<String[]> rows = new ArrayList<>(mdlTable.getRowCount());
        for (int r = 0; r < mdlTable.getRowCount(); r++) {
            String[] row = new String[mdlTable.getColumnCount()];
            for (int c = 0; c < mdlTable.getColumnCount(); c++) {
                Object value = mdlTable.getValueAt(r, c);
                row[c] = value == null ? "" : value.toString();
            }
            rows.add(row);
        }

        try {
            StudentRecordSaver.save(DATA_FILE, rows);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                parent,
                "Could not save records: " + ex.getMessage(),
                "Save Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Builds the left-hand data entry form panel and wires action listeners for
     * adding, editing, and removing student records.
     *
     * @param parent     The parent {@link JFrame} used to anchor modal dialogs
     * @param mdlTable   The backing {@link DefaultTableModel} storing student rows
     * @param tblStudent The {@link JTable} displaying student records
     * @return a configured {@link JPanel} containing the form inputs and action buttons
     */
    private static JPanel createFormPanel(JFrame parent, DefaultTableModel mdlTable, JTable tblStudent) {
        JPanel pnlForm = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: Student ID
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        pnlForm.add(new JLabel("ID:", SwingConstants.RIGHT), gbc);

        gbc.gridx = 1; gbc.weightx = 0.8;
        txtId = new JTextField(10);
        pnlForm.add(txtId, gbc);

        // Row 1: First Name
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.2;
        pnlForm.add(new JLabel("First Name:", SwingConstants.RIGHT), gbc);

        gbc.gridx = 1; gbc.weightx = 0.8;
        txtFirstName = new JTextField(15);
        pnlForm.add(txtFirstName, gbc);

        // Row 2: Last Name
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.2;
        pnlForm.add(new JLabel("Last Name:", SwingConstants.RIGHT), gbc);

        gbc.gridx = 1; gbc.weightx = 0.8;
        txtLastName = new JTextField(15);
        pnlForm.add(txtLastName, gbc);

        // Row 3: Sex (mutually exclusive radio button group)
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.2;
        pnlForm.add(new JLabel("Sex:", SwingConstants.RIGHT), gbc);

        gbc.gridx = 1; gbc.weightx = 0.8;
        JPanel pnlSex = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

        rbtnMale = new JRadioButton("Male");
        rbtnFemale = new JRadioButton("Female");
        rbtnRatherNotSay = new JRadioButton("Prefer not say");

        grpSex = new ButtonGroup();
        grpSex.add(rbtnMale);
        grpSex.add(rbtnFemale);
        grpSex.add(rbtnRatherNotSay);

        pnlSex.add(rbtnMale);
        pnlSex.add(rbtnFemale);
        pnlSex.add(rbtnRatherNotSay);
        pnlForm.add(pnlSex, gbc);

        // Row 4: Phone Number
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.2;
        pnlForm.add(new JLabel("Phone:", SwingConstants.RIGHT), gbc);

        gbc.gridx = 1; gbc.weightx = 0.8;
        txtPhone = new JTextField(15);
        pnlForm.add(txtPhone, gbc);

        // Row 5: Mailing Address (expandable multi-line text area)
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0.2;
        gbc.anchor = GridBagConstraints.NORTH; // Keep label aligned with top of text area
        pnlForm.add(new JLabel("Address:", SwingConstants.RIGHT), gbc);

        gbc.gridx = 1; gbc.weightx = 0.8; gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        txtAddress = new JTextArea(4, 15);
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);
        pnlForm.add(new JScrollPane(txtAddress), gbc);

        // Row 6: CRUD Action Buttons
        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JPanel pnlButton = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton btnRemove = new JButton("Remove");
        JButton btnEdit = new JButton("Edit");
        JButton btnAdd = new JButton("Add");

        pnlButton.add(btnRemove);
        pnlButton.add(btnEdit);
        pnlButton.add(btnAdd);
        pnlForm.add(pnlButton, gbc);

        // Action: Validate inputs, enforce unique ID, and append a new row
        btnAdd.addActionListener(e -> {
            String id = txtId.getText().trim();
            String firstName = txtFirstName.getText().trim();
            String lastName = txtLastName.getText().trim();
            String sex = getSelectedSex();
            String phone = txtPhone.getText().trim();
            String address = txtAddress.getText().trim();

            if (id.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || sex.isEmpty()) {
                JOptionPane.showMessageDialog(
                    parent,
                    "Please fill out ID, First Name, Last Name, and Sex.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            if (isDuplicateId(mdlTable, id, -1)) {
                JOptionPane.showMessageDialog(
                    parent,
                    "A student with ID \"" + id + "\" already exists.",
                    "Duplicate ID",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            mdlTable.addRow(new Object[]{id, firstName, lastName, sex, phone, address});
            persistRecords(parent, mdlTable);
            clearForm(tblStudent);
        });

        // ACTION LISTENER (EDIT): Update the currently selected row after validating inputs
        btnEdit.addActionListener(e -> {
            int viewRow = tblStudent.getSelectedRow();

            if (viewRow == -1) {
                JOptionPane.showMessageDialog(
                    parent,
                    "Select a student row in the table to edit.",
                    "No Selection",
                    JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            String id = txtId.getText().trim();
            String firstName = txtFirstName.getText().trim();
            String lastName = txtLastName.getText().trim();
            String sex = getSelectedSex();
            String phone = txtPhone.getText().trim();
            String address = txtAddress.getText().trim();

            if (id.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || sex.isEmpty()) {
                JOptionPane.showMessageDialog(
                    parent,
                    "Please fill out ID, First Name, Last Name, and Sex.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            int modelRow = tblStudent.convertRowIndexToModel(viewRow);

            if (isDuplicateId(mdlTable, id, modelRow)) {
                JOptionPane.showMessageDialog(
                    parent,
                    "Another student already uses ID \"" + id + "\".",
                    "Duplicate ID",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            mdlTable.setValueAt(id, modelRow, 0);
            mdlTable.setValueAt(firstName, modelRow, 1);
            mdlTable.setValueAt(lastName, modelRow, 2);
            mdlTable.setValueAt(sex, modelRow, 3);
            mdlTable.setValueAt(phone, modelRow, 4);
            mdlTable.setValueAt(address, modelRow, 5);
            persistRecords(parent, mdlTable);
            clearForm(tblStudent);
        });

        // ACTION LISTENER (REMOVE): Confirm deletion and remove the selected row from the model
        btnRemove.addActionListener(e -> {
            int viewRow = tblStudent.getSelectedRow();

            if (viewRow == -1) {
                JOptionPane.showMessageDialog(
                    parent,
                    "Select a student row in the table to remove.",
                    "No Selection",
                    JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                parent,
                "Remove the selected student record?",
                "Confirm Removal",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                int modelRow = tblStudent.convertRowIndexToModel(viewRow);
                mdlTable.removeRow(modelRow);
                persistRecords(parent, mdlTable);
                clearForm(tblStudent);
            }
        });

        return pnlForm;
    }

    /**
     * Builds the right-hand table panel containing a live search bar and a
     * scrollable {@link JTable} backed by a {@link TableRowSorter}.
     *
     * @param mdlTable   the backing {@link DefaultTableModel}
     * @param tblStudent the {@link JTable} to display and filter
     * @return a configured {@link JPanel} containing the search bar and table
     */
    private static JPanel createTablePanel(DefaultTableModel mdlTable, JTable tblStudent) {
        JPanel pnlTable = new JPanel(new BorderLayout(10, 10));

        // NORTH: Search bar container
        JPanel pnlSearch = new JPanel(new BorderLayout(10, 0));
        pnlSearch.add(new JLabel("Enter value to search:"), BorderLayout.WEST);

        JTextField txtSearch = new JTextField();
        pnlSearch.add(txtSearch, BorderLayout.CENTER);
        pnlTable.add(pnlSearch, BorderLayout.NORTH);

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(mdlTable);
        tblStudent.setRowSorter(sorter);

        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            private void applyFilter() {
                String text = txtSearch.getText().trim();
                if (text.isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(text)));
                }
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                applyFilter();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                applyFilter();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                applyFilter();
            }
        });

        JScrollPane pnScroll = new JScrollPane(tblStudent);
        pnlTable.add(pnScroll, BorderLayout.CENTER);

        return pnlTable;
    }

    /**
     * Registers a selection listener on the student table that populates the form fields
     * whenever the user selects a row.
     *
     * @param tblStudent The {@link JTable} to observe for selection changes
     * @param mdlTable   The backing {@link DefaultTableModel} to read values from
     */
    private static void wireTableSelectionListener(JTable tblStudent, DefaultTableModel mdlTable) {
        tblStudent.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }

            int viewRow = tblStudent.getSelectedRow();
            if (viewRow == -1) {
                return;
            }

            int modelRow = tblStudent.convertRowIndexToModel(viewRow);

            txtId.setText(String.valueOf(mdlTable.getValueAt(modelRow, 0)));
            txtFirstName.setText(String.valueOf(mdlTable.getValueAt(modelRow, 1)));
            txtLastName.setText(String.valueOf(mdlTable.getValueAt(modelRow, 2)));
            setSelectedSex(String.valueOf(mdlTable.getValueAt(modelRow, 3)));
            txtPhone.setText(String.valueOf(mdlTable.getValueAt(modelRow, 4)));
            txtAddress.setText(String.valueOf(mdlTable.getValueAt(modelRow, 5)));
        });
    }

    /**
     * Returns the display label of the currently selected sex radio button.
     *
     * @return {@code "Male"}, {@code "Female"}, {@code "Prefer not say"},
     *         or an empty string if no option is selected
     */
    private static String getSelectedSex() {
        if (rbtnMale.isSelected()) return "Male";
        if (rbtnFemale.isSelected()) return "Female";
        if (rbtnRatherNotSay.isSelected()) return "Prefer not say";
        return "";
    }

    /**
     * Selects the radio button matching the provided sex label, or clears the
     * selection if the value does not match a known option.
     *
     * @param sex the label stored in the table model
     */
    private static void setSelectedSex(String sex) {
        if ("Male".equals(sex)) {
            rbtnMale.setSelected(true);
        } else if ("Female".equals(sex)) {
            rbtnFemale.setSelected(true);
        } else if ("Prefer not say".equals(sex)) {
            rbtnRatherNotSay.setSelected(true);
        } else {
            grpSex.clearSelection();
        }
    }

    /**
     * Checks whether the given student ID already exists in the table model,
     * performing a case-insensitive comparison.
     *
     * @param mdlTable       the table model to scan
     * @param id             the student ID to check
     * @param ignoreModelRow a model row index to skip (used when editing an
     *                       existing record), or {@code -1} to check all rows
     * @return {@code true} if a duplicate ID is found; {@code false} otherwise
     */
    private static boolean isDuplicateId(DefaultTableModel mdlTable, String id, int ignoreModelRow) {
        for (int i = 0; i < mdlTable.getRowCount(); i++) {
            if (i == ignoreModelRow) {
                continue;
            }
            if (id.equalsIgnoreCase(String.valueOf(mdlTable.getValueAt(i, 0)))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Resets all form input fields and clears the current table selection.
     *
     * @param tblStudent the {@link JTable} whose selection should be cleared
     */
    private static void clearForm(JTable tblStudent) {
        txtId.setText("");
        txtFirstName.setText("");
        txtLastName.setText("");
        grpSex.clearSelection();
        txtPhone.setText("");
        txtAddress.setText("");
        tblStudent.clearSelection();
    }
}