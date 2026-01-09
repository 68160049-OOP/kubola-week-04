import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab4_3 {
    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setTitle("Hello Program Arituch Mekhora 68160049 n77");
        f.setSize(500, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        f.setLayout(new BorderLayout());

        JPanel p1 = new JPanel();
        p1.setBackground(Color.CYAN);
        p1.setLayout(new FlowLayout());

        JPanel p2 = new JPanel();
        p2.setBackground(Color.LIGHT_GRAY);
        p2.setLayout(new FlowLayout());

        JLabel label1 = new JLabel("Enter your name: ");
        p1.add(label1);

        JTextField nameBox = new JTextField(10);
        p1.add(nameBox);

        JLabel label2 = new JLabel("Result will appear here");

        JButton b1 = new JButton("Send");
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameBox.getText();
                label2.setText("Hello " + name);
            }
        });

        p1.add(b1);
        p2.add(label2);

        f.add(p1, BorderLayout.CENTER);
        f.add(p2, BorderLayout.SOUTH);

        f.setVisible(true);
    }
}