import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Lab4_5 {
    private static int num1, num2;

    public static void main(String[] args) {
        Random rand = new Random();
        num1 = rand.nextInt(10);
        num2 = rand.nextInt(10);

        JFrame frame = new JFrame("Easy Math Quiz");
        frame.setSize(500, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 50));
        frame.setLocationRelativeTo(null);

        JLabel labelNum1 = createStyledLabel(String.valueOf(num1));
        JLabel labelPlus = createStyledLabel("+");
        JLabel labelNum2 = createStyledLabel(String.valueOf(num2));
        JLabel labelEqual = createStyledLabel("=");

        JTextField answerField = new JTextField(5);
        answerField.setFont(new Font("Arial", Font.PLAIN, 20));

        JButton checkButton = new JButton("Check");

        checkButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int userAnswer = Integer.parseInt(answerField.getText());
                    int correctAnswer = num1 + num2;

                    if (userAnswer == correctAnswer) {
                        JOptionPane.showMessageDialog(frame, "Correct! Great job.", "Result", JOptionPane.INFORMATION_MESSAGE);
                        num1 = rand.nextInt(10);
                        num2 = rand.nextInt(10);
                        labelNum1.setText(String.valueOf(num1));
                        labelNum2.setText(String.valueOf(num2));
                        answerField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Wrong! Try again.", "Result", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid number.");
                }
            }
        });

        frame.add(labelNum1);
        frame.add(labelPlus);
        frame.add(labelNum2);
        frame.add(labelEqual);
        frame.add(answerField);
        frame.add(checkButton);

        frame.setVisible(true);
    }

    private static JLabel createStyledLabel(String text) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setPreferredSize(new Dimension(50, 40));
        l.setBorder(new javax.swing.border.LineBorder(Color.BLACK, 1));
        l.setFont(new Font("Arial", Font.BOLD, 18));
        return l;
    }
}