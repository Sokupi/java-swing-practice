import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleCalculator {
    private JFrame frame;
    private JTextField txtFirstDigit;
    private JTextField txtSecondDigit;
    private JLabel lblResult;

    public SimpleCalculator() {
        // JFRAME
        frame = new JFrame("Simple Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);

        // LABEL (FIRST DIGIT)
        JLabel lblFirstDigit = new JLabel("First Digit:");
        lblFirstDigit.setBounds(50, 50, 100, 30);
        txtFirstDigit = new JTextField();
        txtFirstDigit.setBounds(150, 50, 200, 30);
        frame.add(lblFirstDigit);
        frame.add(txtFirstDigit);

        // LABEL (SECOND DIGIT)
        JLabel lblSecondDigit = new JLabel("Second Digit:");
        lblSecondDigit.setBounds(50, 100, 100, 30);
        txtSecondDigit = new JTextField();
        txtSecondDigit.setBounds(150, 100, 200, 30);
        frame.add(lblSecondDigit);
        frame.add(txtSecondDigit);

        // BUTTON (OPERATORS)
        JButton btnAdd = new JButton("+");
        btnAdd.setBounds(50, 150, 50, 30);
        JButton btnSubtract = new JButton("-");
        btnSubtract.setBounds(110, 150, 50, 30);
        JButton btnMultiply = new JButton("*");
        btnMultiply.setBounds(170, 150, 50, 30);
        JButton btnDivide = new JButton("/");
        btnDivide.setBounds(230, 150, 50, 30);
        frame.add(btnAdd);
        frame.add(btnSubtract);
        frame.add(btnMultiply);
        frame.add(btnDivide);

        // LABEL (RESULT)
        lblResult = new JLabel("Result:");
        lblResult.setBounds(50, 200, 250, 30);
        frame.add(lblResult);

        // ACTION LISTENERS
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculate("+");
            }
        });

        btnSubtract.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculate("-");
            }
        });

        btnMultiply.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculate("*");
            }
        });

        btnDivide.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculate("/");
            }
        });

        frame.setVisible(true);
    }

    // FUNCTION (OPERATORS)
    private void calculate(String operator) {
        String rawFirst = txtFirstDigit.getText().trim();
        String rawSecond = txtSecondDigit.getText().trim();

        if (rawFirst.isEmpty() || rawSecond.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please enter both digits.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double firstDigit = Double.parseDouble(rawFirst);
            double secondDigit = Double.parseDouble(rawSecond);
            double result;

            switch (operator) {
                case "+":
                    result = firstDigit + secondDigit;
                    break;

                case "-":
                    result = firstDigit - secondDigit;
                    break;

                case "*":
                    result = firstDigit * secondDigit;
                    break;

                case "/":
                    if (secondDigit == 0) {
                        JOptionPane.showMessageDialog(frame, "Cannot divide by zero.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    } else {
                        result = firstDigit / secondDigit;
                    }
                    break;

                default:
                    return;
            }

            lblResult.setText("Result: " + result);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SimpleCalculator();
            }
        });
    }
}