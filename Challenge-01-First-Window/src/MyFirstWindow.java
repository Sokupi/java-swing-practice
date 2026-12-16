import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MyFirstWindow {
    public static void main(String[] args) {
        // WINDOW
        JFrame frame = new JFrame("My First Application");
        frame.setSize(400, 300); // Size of the Window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Sets up the Close button
        frame.setLayout(null); // Makes the position absolute

        // LABEL
        JLabel label = new JLabel("Welcome to My Java Application!"); // The text of the label
        label.setBounds(80, 50, 250, 30); // Size of the Label

        // BUTTON
        JButton button = new JButton("Click Me"); // The text of the button
        button.setBounds(140, 120, 100, 30); // Size of the button

        // ACTION LISTENER (BUTTON)
        button.addActionListener(new ActionListener() { // Gives the button the ability to wait for an action
            @Override // Tells Java that we're making our own instructions
            public void actionPerformed(ActionEvent e) { // Everything in this function runs when the button is clicked
                label.setText("You clicked the button!");
            }
        });

        // ADDING COMPONENTS TO THE FRAME
        frame.add(label);
        frame.add(button);

        // MAKE THE WINDOW VISIBLE
        frame.setVisible(true);
    }
}