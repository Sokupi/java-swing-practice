import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentRecordManagementSystem {
    public static void main(String[] args) {
        // WINDOW: Main
        JFrame frame = new JFrame("Student Record Management System");
        frame.setSize(950, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10)); // Adds 10 pixels padding on each side per direction

        // NORTH: Title Header
        JLabel lblTitle = new JLabel("Manage Students", SwingConstants.CENTER);
        lblTitle.setFont(new Font(
            "Arial",
            Font.BOLD,
            24
        ));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));

        // CENTER: Main Split Container(Left - Form, Right - Table)
        JPanel pnlMain = new JPanel(new GridLayout(1, 2, 20, 0));
        pnlMain.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        // COMPONENTS AND WINDOW
        frame.add(lblTitle, BorderLayout.NORTH);
        frame.add(pnlMain, BorderLayout.CENTER);

        pnlMain.add(createFormPanel());
        pnlMain.add(createTablePanel());

        frame.setVisible(true);
    }

    /*
        Creates the form panel.
    */
    private static JPanel createFormPanel() { // Added 'static'
        // PANEL
        JPanel pnlForm = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: ID
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        pnlForm.add(new JLabel("IH:", SwingConstants.RIGHT), gbc);

        gbc.gridx = 1; gbc.weightx = 0.8;
        JTextField txtId = new JTextField(10);
        pnlForm.add(txtId, gbc);

        // ROW 1: First Name
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.2;
        pnlForm.add(new JLabel("First Name:", SwingConstants.RIGHT), gbc);

        gbc.gridx = 1; gbc.weightx = 0.8;
        JTextField txtFirstName = new JTextField(15);
        pnlForm.add(txtFirstName, gbc);

        // ROW 2: Last Name
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.2;
        pnlForm.add(new JLabel("Last Name:", SwingConstants.RIGHT), gbc); // Added RIGHT alignment

        gbc.gridx = 1; gbc.weightx = 0.8;
        JTextField txtLastName = new JTextField(15);
        pnlForm.add(txtLastName, gbc);

        // ROW 3: Sex
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.2;
        pnlForm.add(new JLabel("Sex:", SwingConstants.RIGHT), gbc);

        gbc.gridx = 1; gbc.weightx = 0.8;
        JPanel pnlSex = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

        JRadioButton rbtnMale = new JRadioButton("Male");
        JRadioButton rbtnFemale = new JRadioButton("Female");
        JRadioButton rbtnRathernotSay = new JRadioButton("Prefer not say");
        ButtonGroup grpSex = new ButtonGroup();

        grpSex.add(rbtnMale);
        grpSex.add(rbtnFemale);
        grpSex.add(rbtnRathernotSay);

        pnlSex.add(rbtnMale);
        pnlSex.add(rbtnFemale);
        pnlSex.add(rbtnRathernotSay); // Added missing radio button to panel
        pnlForm.add(pnlSex, gbc);      // Removed duplicate line

        // ROW 4: Phone
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.2;
        pnlForm.add(new JLabel("Phone:", SwingConstants.RIGHT), gbc);

        gbc.gridx = 1; gbc.weightx = 0.8;
        JTextField txtPhone = new JTextField(15);
        pnlForm.add(txtPhone, gbc);

        // ROW 5: Address
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0.2;
        gbc.anchor = GridBagConstraints.NORTH; // Aligns label to the top of the text area
        pnlForm.add(new JLabel("Address:", SwingConstants.RIGHT), gbc); // Added colon

        gbc.gridx = 1; gbc.weightx = 0.8; gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        JTextArea txtAddress = new JTextArea(4, 15);
        txtAddress.setLineWrap(true);
        pnlForm.add(new JScrollPane(txtAddress), gbc);

        // ROW 6: Button Panel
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

        return pnlForm;
    }

    /*
        Creates the right side of the window
    */
    private static JPanel createTablePanel() { // Added 'static'
        JPanel pnlTable = new JPanel(new BorderLayout(10, 10));

        // TOP SEARCH BAR
        JPanel pnlSearch = new JPanel(new BorderLayout(10, 0));
        pnlSearch.add(new JLabel("Enter value to search:"), BorderLayout.WEST);

        JTextField txtSearch = new JTextField();
        pnlSearch.add(txtSearch, BorderLayout.CENTER);
        pnlTable.add(pnlSearch, BorderLayout.NORTH);

        // CENTER TABLE
        String[] columns = {
            "Id",
            "First Name",
            "Last Name",
            "Sex",
            "Phone",
            "Address"
        };

        DefaultTableModel mdlTable = new DefaultTableModel(columns, 0);
        JTable tblStudent = new JTable(mdlTable);

        JScrollPane pnScroll = new JScrollPane(tblStudent);
        pnlTable.add(pnScroll, BorderLayout.CENTER);

        return pnlTable;
    }
}
