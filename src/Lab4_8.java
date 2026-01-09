import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab4_8 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("BMI Calculator");
        frame.setSize(350, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(4, 2, 10, 10));
        frame.setLocationRelativeTo(null);

        JLabel weightLabel = new JLabel(" Weight (kg):");
        JTextField weightField = new JTextField();
        JLabel heightLabel = new JLabel(" Height (cm):");
        JTextField heightField = new JTextField();

        JButton calcButton = new JButton("Calculate BMI");
        JLabel resultLabel = new JLabel("Result: -", JLabel.CENTER);
        resultLabel.setFont(new Font("Tahoma", Font.BOLD, 14));

        calcButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double weight = Double.parseDouble(weightField.getText());
                    double heightCm = Double.parseDouble(heightField.getText());
                    double heightM = heightCm / 100;
                    double bmi = weight / (heightM * heightM);

                    String category;
                    if (bmi < 18.5) {
                        category = "Underweight";
                        resultLabel.setForeground(Color.BLUE);
                    } else if (bmi < 25) {
                        category = "Normal weight";
                        resultLabel.setForeground(new Color(0, 128, 0)); // สีเขียว
                    } else if (bmi < 30) {
                        category = "Overweight";
                        resultLabel.setForeground(Color.ORANGE);
                    } else {
                        category = "Obese";
                        resultLabel.setForeground(Color.RED);
                    }

                    resultLabel.setText(String.format("BMI: %.2f (%s)", bmi, category));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        frame.add(weightLabel);
        frame.add(weightField);
        frame.add(heightLabel);
        frame.add(heightField);
        frame.add(new JLabel(""));
        frame.add(calcButton);
        frame.add(new JLabel(" Summary:"));
        frame.add(resultLabel);

        frame.setVisible(true);
    }
}
