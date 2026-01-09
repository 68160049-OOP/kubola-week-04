import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lab4_2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("My Hello App");
        frame.setSize(300, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JLabel label = new JLabel("Enter your name:");
        JTextField textField = new JTextField(15);
        JButton button = new JButton("Send");

        JLabel displayLabel = new JLabel("");
        displayLabel.setFont(new Font("Tahoma", Font.BOLD, 14));

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = textField.getText();
                if(!name.trim().isEmpty()) {
                    displayLabel.setText("Hello " + name + "!");
                } else {
                    displayLabel.setText("Please enter your name.");
                }
            }
        });

        frame.add(label);
        frame.add(textField);
        frame.add(button);
        frame.add(displayLabel);

        frame.setVisible(true);
    }
}