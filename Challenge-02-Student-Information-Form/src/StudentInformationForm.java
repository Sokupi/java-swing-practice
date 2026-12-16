import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentInformationForm {
    public static void main(String[] args) {
        // WINDOW
        JFrame frame = new JFrame("Student Information Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);

        // LABEL (FIRST NAME)
        JLabel lblfirstName = new JLabel("First Name:");
        lblfirstName.setBounds(20, 20, 100, 25);
        JTextField txtfirstName = new JTextField();
        txtfirstName.setBounds(120, 20, 200, 25);
        frame.add(lblfirstName);
        frame.add(txtfirstName);

        // LABEL (LAST NAME)
        JLabel lbllastName = new JLabel("Last Name:");
        lbllastName.setBounds(20, 60, 100, 25);
        JTextField txtlastName = new JTextField();
        txtlastName.setBounds(120, 60, 200, 25);
        frame.add(lbllastName);
        frame.add(txtlastName);

        // LABEL (STUDENT ID)
        JLabel lblstudentID = new JLabel("Student ID:");
        lblstudentID.setBounds(20, 100, 100, 25);
        JTextField txtstudentID = new JTextField();
        txtstudentID.setBounds(120, 100, 200, 25);
        frame.add(lblstudentID);
        frame.add(txtstudentID);
        
        // BUTTON (SUBMIT)
        JButton btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(50, 150, 100, 30);
        frame.add(btnSubmit);

        // BUTTON (CLEAR)
        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(200, 150, 100, 30);
        frame.add(btnClear);

        // ACTION LISTENER (SUBMIT BUTTON)
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String firstName = txtfirstName.getText();
                String lastName = txtlastName.getText();
                String studentID = txtstudentID.getText();

                if (firstName.isEmpty() || lastName.isEmpty() || studentID.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill in all fields", "ERROR", JOptionPane.WARNING_MESSAGE);
                }

                else {
                    String info = "First Name: " + firstName + "\n" +
                            "Last Name: " + lastName + "\n" +
                            "Student ID:  " + studentID;

                    JOptionPane.showMessageDialog(frame, info, "Student Information", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        // ACTION LISTENER (CLEAR BUTTON)
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtfirstName.setText("");
                txtlastName.setText("");
                txtstudentID.setText("");
            }
        });

        // DISPLAY WINDOW
        frame.setVisible(true);
    }
}
