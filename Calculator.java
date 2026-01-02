import java.awt.*;
import java.awt.event.*;

public class Calculator extends Frame implements ActionListener {

    TextField display;
    double num1 = 0, num2 = 0, result = 0;
    char operator;

     Calculator() {
        setTitle(" Calculator");
        setSize(300, 350);
        setLayout(null);
        setVisible(true);

        display = new TextField();
        display.setBounds(30, 50, 230, 30);
        display.setEditable(false);
        add(display);

        String btnText[] = {
            "7","8","9","/",
            "4","5","6","*",
            "1","2","3","-",
            "0","C","=","+"
        };

        int x = 30, y = 100;
        for (int i = 0; i < btnText.length; i++) {
            Button b = new Button(btnText[i]);
            b.setBounds(x, y, 50, 40);
            b.addActionListener(this);
            add(b);

            x += 60;
            if ((i + 1) % 4 == 0) {
                x = 30;
                y += 50;
            }
        }

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        // Number buttons
        if (cmd.charAt(0) >= '0' && cmd.charAt(0) <= '9') {
            display.setText(display.getText() + cmd);
        }

        // Clear
        else if (cmd.equals("C")) {
            display.setText("");
            num1 = num2 = result = 0;
        }

        // Operator buttons
        else if (cmd.equals("+") || cmd.equals("-") ||
                 cmd.equals("*") || cmd.equals("/")) {
            try {
                num1 = Double.parseDouble(display.getText());
                operator = cmd.charAt(0);
                display.setText("");
            } catch (NumberFormatException ex) {
                display.setText("Error");
            }
        }

        // Equals
        else if (cmd.equals("=")) {
            try {
                num2 = Double.parseDouble(display.getText());

                switch (operator) {
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/':
                        if (num2 == 0)
                            throw new ArithmeticException("Divide by zero");
                        result = num1 / num2;
                        break;
                }
                display.setText(String.valueOf(result));

            } catch (ArithmeticException ex) {
                display.setText("Divide by Zero");
            } catch (NumberFormatException ex) {
                display.setText("Error");
            }
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
