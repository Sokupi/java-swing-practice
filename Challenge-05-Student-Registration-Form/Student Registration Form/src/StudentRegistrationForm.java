import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class StudentRegistrationForm {
    public static void main(String[] args) {
        // WINDOW
        JFrame frame = new JFrame("Student Registration Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 480);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);

        // LABEL AND TEXT FIELD (NAME)
        JLabel lblName = new JLabel("Name");
        lblName.setBounds(50, 25, 100, 30);

        JTextField txtName = new JTextField();
        txtName.setBounds(100, 25, 300, 30);

        // LABEL AND TEXT FIELD (EMAIL)
        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(50, 75, 100, 30);

        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(100, 75, 300, 30);

        // LABEL AND COMBO BOX (COURSE)
        JLabel lblCourse = new JLabel("Course");
        lblCourse.setBounds(40, 125, 100, 30);

        String[] course = {
            "Computer Science",
            "Information Technology",
            "Information Systems",
            "Computer Engineering",
            "Entertainment and Multimedia Computing"
        };

        JComboBox<String> cmbCourse = new JComboBox<>(course);
        cmbCourse.setBounds(100, 125, 300, 30);

        // LABEL AND COMBO BOX (YEAR LEVEL)
        JLabel lblYearLevel = new JLabel("Year Level");
        lblYearLevel.setBounds(25, 175, 100, 30);

        String[] yearLevels = {"1st Year", "2nd Year", "3rd Year", "4th Year"};

        JComboBox<String> cmbYearLevel = new JComboBox<>(yearLevels);
        cmbYearLevel.setBounds(100, 175, 300, 30);

        // LABEL AND RADIO BUTTON (GENDER)
        JLabel lblGender = new JLabel("Gender");
        lblGender.setBounds(40, 225, 100, 30);

        JRadioButton rbtnMale = new JRadioButton("Male");
        rbtnMale.setBounds(100, 225, 100, 30);
        JRadioButton rbtnFemale = new JRadioButton("Female");
        rbtnFemale.setBounds(200, 225, 100, 30);
        JRadioButton rbtnPreferNotSay = new JRadioButton("Prefer not say");
        rbtnPreferNotSay.setBounds(300, 225, 100, 30);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rbtnMale);
        genderGroup.add(rbtnFemale);
        genderGroup.add(rbtnPreferNotSay);

        // LABEL AND CHECKBOX (INTERESTS)
        JLabel lblInterests = new JLabel("Interests");
        lblInterests.setBounds(40, 275, 100, 30);

        JCheckBox chkProgramming = new JCheckBox("Programming");
        chkProgramming.setBounds(100, 275, 150, 30);
        JCheckBox chkGaming = new JCheckBox("Gaming");
        chkGaming.setBounds(100, 300, 150, 30);
        JCheckBox chkSports = new JCheckBox("Sports");
        chkSports.setBounds(100, 325, 150, 30);
        JCheckBox chkMusic = new JCheckBox("Music");
        chkMusic.setBounds(100, 350, 150, 30);

        // BUTTON (SUBMIT AND CLEAR)
        JButton btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(100, 400, 80, 30);

        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(200, 400, 80, 30);

        // ACTION LISTENERS
        btnSubmit.addActionListener(e -> {
            String name = txtName.getText().trim();
            String email = txtEmail.getText().trim();

            // CONDITION (CHECKS IF ALL FIELDS ARE FILLED)
            if (name.isEmpty() || email.isEmpty() ||
                cmbCourse.getSelectedIndex() == -1 || cmbYearLevel.getSelectedIndex() == -1 ||
                (!rbtnMale.isSelected() && !rbtnFemale.isSelected()) ||
                (!chkProgramming.isSelected() && !chkGaming.isSelected() && !chkSports.isSelected() && !chkMusic.isSelected())) {
                JOptionPane.showMessageDialog(
                    frame, 
                    "Please fill in all fields", 
                    "ERROR", 
                    JOptionPane.WARNING_MESSAGE);
            }

            // CONDITION: CHECKS IF NAME CONTAINS ONLY LETTERS AND SPACES
            else if (!name.matches("[a-zA-Z ]+")) {
                JOptionPane.showMessageDialog(
                    frame, 
                    "Please enter letters only", 
                    "ERROR", 
                    JOptionPane.WARNING_MESSAGE);
            }

            // CONDITION: Checks if email is valid
            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                JOptionPane.showMessageDialog(
                    frame,
                    "Please enter a valid email address.",
                    "Invalid Email",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            else {
                String gender = "";

                // CONDITION: Updates based on what user has chosen
                if (rbtnMale.isSelected()) {
                    gender = "Male";
                }
                else if (rbtnFemale.isSelected()) {
                    gender = "Female";
                }
                else if (rbtnPreferNotSay.isSelected()) {
                    gender = "Prefer not say";
                }

                StringBuilder interestItems = new StringBuilder();

                if (chkProgramming.isSelected()) 
                    interestItems.append ("<li>Programming</li>");
                if (chkGaming.isSelected())      
                    interestItems.append("<li>Gaming</li>");
                if (chkSports.isSelected())      
                    interestItems.append("<li>Sports</li>");
                if (chkMusic.isSelected())       
                    interestItems.append("<li>Music</li>");

                String htmlSummary = "<html><body style='font-family:Segoe UI,Arial,sans-serif; margin:4px; color:#1f2937;'>"
                        + "<div style='font-size:15px; font-weight:bold; color:#0f172a; margin-bottom:8px;'>"
                        + "Student Registration Summary</div>"
                        + "<table cellpadding='3' cellspacing='0' style='font-size:12px;'>"
                        + "<tr><td style='color:#64748b; padding-right:10px;'><b>Full Name:</b></td><td>" + escapeHtml(name) + "</td></tr>"
                        + "<tr><td style='color:#64748b; padding-right:10px;'><b>Email:</b></td><td>" + escapeHtml(email) + "</td></tr>"
                        + "<tr><td style='color:#64748b; padding-right:10px;'><b>Course:</b></td><td>" + escapeHtml(String.valueOf(cmbCourse.getSelectedItem())) + "</td></tr>"
                        + "<tr><td style='color:#64748b; padding-right:10px;'><b>Year Level:</b></td><td>" + escapeHtml(String.valueOf(cmbYearLevel.getSelectedItem())) + "</td></tr>"
                        + "<tr><td style='color:#64748b; padding-right:10px;'><b>Gender:</b></td><td>" + gender + "</td></tr>"
                        + "</table>"
                        + "<div style='margin-top:8px; font-size:12px;'><b>Interests:</b>"
                        + "<ul style='margin:4px 0 0 18px; padding:0;'>" + interestItems + "</ul>"
                        + "</div>"
                        + "</body></html>";

                javax.swing.JEditorPane summaryPane = new javax.swing.JEditorPane("text/html", htmlSummary);
                summaryPane.setEditable(false);
                summaryPane.setOpaque(false);
                summaryPane.putClientProperty(javax.swing.JEditorPane.HONOR_DISPLAY_PROPERTIES, Boolean.TRUE);

                javax.swing.JPanel card = new javax.swing.JPanel(new java.awt.BorderLayout(12, 0));
                card.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                        javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225), 1, true),
                        javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16)
                ));
                card.setBackground(new java.awt.Color(248, 250, 252));
                card.add(summaryPane, java.awt.BorderLayout.CENTER);

                JOptionPane.showMessageDialog(
                        frame,
                        card,
                        "Registration Summary",
                        JOptionPane.PLAIN_MESSAGE
                );
            }
        });

        // ACTION LISTENER: CLEAR BUTTON
        btnClear.addActionListener(e -> {
            // WINDOW (CONFIRM)
            int confirm = JOptionPane.showConfirmDialog(
                frame,
                "Are you sure you want to clear the form?",
                "Confirm",
                JOptionPane.YES_NO_OPTION
            );

            // CONDITION: Clears if user clicked "Yes"
            if (confirm == JOptionPane.YES_OPTION) {
                txtName.setText("");
                txtEmail.setText("");
                cmbCourse.setSelectedIndex(-1);
                cmbYearLevel.setSelectedIndex(-1);
                genderGroup.clearSelection();
                chkProgramming.setSelected(false);
                chkGaming.setSelected(false);
                chkSports.setSelected(false);
                chkMusic.setSelected(false);
            }
        });

        // WINDOW AND COMPONENTS
        frame.add(lblName);
        frame.add(txtName);

        frame.add(lblEmail);
        frame.add(txtEmail);

        frame.add(lblCourse);
        frame.add(cmbCourse);

        frame.add(lblYearLevel);
        frame.add(cmbYearLevel);

        frame.add(lblGender);
        frame.add(rbtnMale);
        frame.add(rbtnFemale);
        frame.add(rbtnPreferNotSay);

        frame.add(lblInterests);
        frame.add(chkProgramming);
        frame.add(chkGaming);
        frame.add(chkSports);
        frame.add(chkMusic);

        frame.add(btnSubmit);
        frame.add(btnClear);

        frame.setVisible(true);
    }

    private static String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;");
    }
}