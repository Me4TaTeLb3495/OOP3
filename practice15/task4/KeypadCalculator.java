package practice15.task4;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.math.MathContext;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/** Калькулятор с экраном и цифровой клавиатурой. */
public class KeypadCalculator extends JFrame {
    private final JTextField display = new JTextField("0");
    private BigDecimal storedValue;
    private String pendingOperation;
    private boolean replaceDisplay = true;

    public KeypadCalculator() {
        super("Калькулятор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(7, 7));

        display.setEditable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setFont(new Font(Font.MONOSPACED, Font.BOLD, 28));
        display.setColumns(14);
        add(display, BorderLayout.NORTH);

        JPanel keys = new JPanel(new GridLayout(4, 4, 6, 6));
        String[] labels = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "C", "0", ".", "+"
        };
        for (String label : labels) {
            JButton key = new JButton(label);
            key.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 20));
            key.addActionListener(event -> pressKey(label));
            keys.add(key);
        }
        JButton equals = new JButton("=");
        equals.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        equals.addActionListener(event -> calculateResult());

        JPanel lower = new JPanel(new BorderLayout(6, 6));
        lower.add(keys, BorderLayout.CENTER);
        lower.add(equals, BorderLayout.SOUTH);
        add(lower, BorderLayout.CENTER);

        setSize(360, 390);
        setLocationRelativeTo(null);
    }

    private void pressKey(String key) {
        if ("0123456789".contains(key) && key.length() == 1) {
            enterDigit(key);
        } else if (".".equals(key)) {
            enterDecimalPoint();
        } else if ("C".equals(key)) {
            clearAll();
        } else {
            chooseOperation(key);
        }
    }

    private void enterDigit(String digit) {
        if (replaceDisplay || "0".equals(display.getText()) || "Ошибка".equals(display.getText())) {
            display.setText(digit);
            replaceDisplay = false;
        } else {
            display.setText(display.getText() + digit);
        }
    }

    private void enterDecimalPoint() {
        if (replaceDisplay) {
            display.setText("0.");
            replaceDisplay = false;
        } else if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }

    private void chooseOperation(String operation) {
        try {
            if (storedValue != null && pendingOperation != null && !replaceDisplay) {
                calculateResult();
            }
            storedValue = currentNumber();
            pendingOperation = operation;
            replaceDisplay = true;
        } catch (NumberFormatException exception) {
            display.setText("Ошибка");
            clearCalculation();
        }
    }

    private void calculateResult() {
        if (storedValue == null || pendingOperation == null) return;
        try {
            BigDecimal second = currentNumber();
            BigDecimal result;
            switch (pendingOperation) {
                case "+": result = storedValue.add(second); break;
                case "-": result = storedValue.subtract(second); break;
                case "*": result = storedValue.multiply(second); break;
                case "/":
                    if (second.compareTo(BigDecimal.ZERO) == 0) {
                        display.setText("Ошибка");
                        clearCalculation();
                        replaceDisplay = true;
                        return;
                    }
                    result = storedValue.divide(second, MathContext.DECIMAL64);
                    break;
                default: return;
            }
            display.setText(result.stripTrailingZeros().toPlainString());
            clearCalculation();
            replaceDisplay = true;
        } catch (NumberFormatException exception) {
            display.setText("Ошибка");
            clearCalculation();
        }
    }

    private BigDecimal currentNumber() {
        return new BigDecimal(display.getText());
    }

    private void clearCalculation() {
        storedValue = null;
        pendingOperation = null;
    }

    private void clearAll() {
        display.setText("0");
        clearCalculation();
        replaceDisplay = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KeypadCalculator().setVisible(true));
    }
}
