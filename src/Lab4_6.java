import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Lab4_6 {
    private static int num1, num2, correctAnswer;
    private static String currentOp;
    private static final String[] operators = {"+", "-", "*"};

    public static void main(String[] args) {
        Random rand = new Random();

        JFrame frame = new JFrame("Easy Math Quiz (Advanced)");
        frame.setSize(550, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 50));
        frame.setLocationRelativeTo(null);

        JLabel labelNum1 = createStyledLabel("");
        JLabel labelOp = createStyledLabel("");
        JLabel labelNum2 = createStyledLabel("");
        JLabel labelEqual = createStyledLabel("=");

        JTextField answerField = new JTextField(5);
        answerField.setFont(new Font("Arial", Font.PLAIN, 20));

        JButton checkButton = new JButton("Check");

        Runnable generateQuiz = () -> {
            num1 = rand.nextInt(12) + 1;
            num2 = rand.nextInt(12) + 1;
            currentOp = operators[rand.nextInt(operators.length)];

            switch (currentOp) {
                case "+": correctAnswer = num1 + num2; break;
                case "-": correctAnswer = num1 - num2; break;
                case "*": correctAnswer = num1 * num2; break;
            }

            labelNum1.setText(String.valueOf(num1));
            labelOp.setText(currentOp);
            labelNum2.setText(String.valueOf(num2));
            answerField.setText("");
        };

        generateQuiz.run();

        checkButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int userAnswer = Integer.parseInt(answerField.getText());
                    if (userAnswer == correctAnswer) {
                        JOptionPane.showMessageDialog(frame, "Correct! Well done.");
                        generateQuiz.run();
                    } else {
                        JOptionPane.showMessageDialog(frame, "Wrong! The answer was " + correctAnswer, "Try Again", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a number.");
                }
            }
        });

        frame.add(labelNum1);
        frame.add(labelOp);
        frame.add(labelNum2);
        frame.add(labelEqual);
        frame.add(answerField);
        frame.add(checkButton);

        frame.setVisible(true);
    }

    private static JLabel createStyledLabel(String text) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setPreferredSize(new Dimension(60, 45));
        l.setBorder(new javax.swing.border.LineBorder(Color.BLACK, 1));
        l.setFont(new Font("Arial", Font.BOLD, 20));
        return l;
    }
}
