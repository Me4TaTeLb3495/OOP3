package practice15.task1;

import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/** Калькулятор двух введённых чисел с четырьмя арифметическими действиями. */
public class ArithmeticPanel extends JFrame {
    private final JTextField firstValue = new JTextField(10);
    private final JTextField secondValue = new JTextField(10);
    private final JLabel answer = new JLabel("Результат появится здесь");

    public ArithmeticPanel() {
        super("Действия с двумя числами");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.CENTER, 12, 12));

        add(new JLabel("Первое число"));
        add(firstValue);
        add(new JLabel("Второе число"));
        add(secondValue);

        JPanel operations = new JPanel(new GridLayout(1, 4, 7, 7));
        addOperation(operations, "Сложить", "+");
        addOperation(operations, "Вычесть", "-");
        addOperation(operations, "Умножить", "*");
        addOperation(operations, "Разделить", "/");
        add(operations);
        add(answer);

        setSize(430, 210);
        setLocationRelativeTo(null);
    }

    private void addOperation(JPanel panel, String caption, String operation) {
        JButton button = new JButton(caption);
        button.addActionListener(new OperationListener(operation));
        panel.add(button);
    }

    /** Нестатический внутренний класс-обработчик кнопок. */
    private class OperationListener implements ActionListener {
        private final String operation;

        private OperationListener(String operation) {
            this.operation = operation;
        }

        @Override
        public void actionPerformed(ActionEvent event) {
            try {
                double left = Double.parseDouble(firstValue.getText().trim().replace(',', '.'));
                double right = Double.parseDouble(secondValue.getText().trim().replace(',', '.'));
                double result;
                switch (operation) {
                    case "+": result = left + right; break;
                    case "-": result = left - right; break;
                    case "*": result = left * right; break;
                    case "/":
                        if (right == 0.0) {
                            JOptionPane.showMessageDialog(ArithmeticPanel.this,
                                    "Деление на ноль невозможно.", "Ошибка", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        result = left / right;
                        break;
                    default: throw new IllegalStateException("Неизвестная операция");
                }
                answer.setText("Результат: " + result);
            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(ArithmeticPanel.this,
                        "Введите два корректных числа.", "Неверный ввод", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ArithmeticPanel().setVisible(true));
    }
}
