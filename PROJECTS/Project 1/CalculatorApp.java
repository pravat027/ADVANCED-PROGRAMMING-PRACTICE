import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorApp extends JFrame implements ActionListener {
    private JTextField textField;
    private String firstNumber = "";
    private String operator = "";
    private String secondNumber = "";

    public CalculatorApp() {
        setTitle("Calculator");
        setSize(350, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        // Text field
        textField = new JTextField();
        textField.setBounds(30, 40, 270, 40);
        textField.setEditable(false);
        textField.setHorizontalAlignment(SwingConstants.RIGHT);
        textField.setFont(new Font("Arial", Font.BOLD, 20));
        add(textField);

        // Buttons
        String[] buttons = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "0","C","=","+"
        };

        int x = 30, y = 100;
        for (int i = 0; i < buttons.length; i++) {
            JButton button = new JButton(buttons[i]);
            button.setBounds(x, y, 60, 40);
            button.setFont(new Font("Arial", Font.BOLD, 16));
            add(button);
            button.addActionListener(this);
            x += 70;
            if ((i + 1) % 4 == 0) {
                x = 30;
                y += 50;
            }
        }

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if ("0123456789".contains(cmd)) {
            if (operator.isEmpty()) {
                firstNumber += cmd;
            } else {
                secondNumber += cmd;
            }
            textField.setText(firstNumber + operator + secondNumber);
        } else if ("+-*/".contains(cmd)) {
            if (!firstNumber.isEmpty() && secondNumber.isEmpty()) {
                operator = cmd;
                textField.setText(firstNumber + operator);
            }
        } else if (cmd.equals("C")) {
            firstNumber = "";
            operator = "";
            secondNumber = "";
            textField.setText("");
        } else if (cmd.equals("=")) {
            if (!firstNumber.isEmpty() && !operator.isEmpty() && !secondNumber.isEmpty()) {
                double num1 = Double.parseDouble(firstNumber);
                double num2 = Double.parseDouble(secondNumber);
                double result = 0;

                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/":
                        if (num2 != 0) result = num1 / num2;
                        else { textField.setText("Cannot divide by 0"); return; }
                        break;
                }

                textField.setText(firstNumber + operator + secondNumber + " = " + result);
                firstNumber = "" + result; // allow further operations
                operator = "";
                secondNumber = "";
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorApp());
    }
}
