import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab4_4 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Hello Program Arituch Mekhora 68160049 n77");
        frame.setSize(600, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 20));
        frame.setLocationRelativeTo(null);

        JTextField midField = new JTextField(5);
        JTextField finalField = new JTextField(5);
        JTextField hwField = new JTextField(5);

        JButton gradeButton = new JButton("Grade");
        JLabel resultLabel = new JLabel("[ Result ]");

        resultLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        resultLabel.setPreferredSize(new Dimension(80, 25));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);

        gradeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double m = Double.parseDouble(midField.getText());
                    double f = Double.parseDouble(finalField.getText());
                    double h = Double.parseDouble(hwField.getText());

                    if (m > 30 || f > 30 || h > 40) {
                        JOptionPane.showMessageDialog(frame, "Score exceeds limit!");
                        return;
                    }

                    double total = m + f + h;
                    String g;
                    if (total >= 80) g = "A";
                    else if (total >= 70) g = "B";
                    else if (total >= 60) g = "C";
                    else if (total >= 50) g = "D";
                    else g = "F";

                    resultLabel.setText(g);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter numbers only.");
                }
            }
        });

        frame.add(new JLabel("Scores:"));
        frame.add(midField);
        frame.add(finalField);
        frame.add(hwField);
        frame.add(gradeButton);
        frame.add(resultLabel);

        frame.setVisible(true);
    }
}
