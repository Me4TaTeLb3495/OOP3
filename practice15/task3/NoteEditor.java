package practice15.task3;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/** Окно с меню «Файл», «Правка», «Справка», полем ввода и двумя кнопками. */
public class NoteEditor extends JFrame {
    private final JTextField lineInput = new JTextField();
    private final JTextArea document = new JTextArea(12, 38);

    public NoteEditor() {
        super("Текстовая заметка");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        createMenu();

        JPanel inputPanel = new JPanel(new BorderLayout(6, 6));
        inputPanel.add(lineInput, BorderLayout.CENTER);
        JButton appendButton = new JButton("Добавить строку");
        appendButton.addActionListener(event -> appendInput());
        JButton clearButton = new JButton("Очистить текст");
        clearButton.addActionListener(event -> document.setText(""));
        JPanel actions = new JPanel(new GridLayout(1, 2, 8, 0));
        actions.add(appendButton);
        actions.add(clearButton);
        inputPanel.add(actions, BorderLayout.SOUTH);

        document.setLineWrap(true);
        document.setWrapStyleWord(true);
        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(document), BorderLayout.CENTER);

        setSize(570, 390);
        setLocationRelativeTo(null);
    }

    private void createMenu() {
        JMenuBar bar = new JMenuBar();
        JMenu fileMenu = new JMenu("Файл");
        JMenu editMenu = new JMenu("Правка");
        JMenu helpMenu = new JMenu("Справка");

        JMenuItem saveItem = new JMenuItem("Сохранить");
        saveItem.addActionListener(this::saveDocument);
        JMenuItem exitItem = new JMenuItem("Выйти");
        exitItem.addActionListener(event -> dispose());
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenuItem copyItem = new JMenuItem("Копировать");
        copyItem.addActionListener(event -> document.copy());
        JMenuItem cutItem = new JMenuItem("Вырезать");
        cutItem.addActionListener(event -> document.cut());
        JMenuItem pasteItem = new JMenuItem("Вставить");
        pasteItem.addActionListener(event -> document.paste());
        editMenu.add(copyItem);
        editMenu.add(cutItem);
        editMenu.add(pasteItem);

        JMenuItem aboutItem = new JMenuItem("О программе");
        aboutItem.addActionListener(event -> JOptionPane.showMessageDialog(this,
                "Небольшой редактор заметок. Текст можно сохранить в файл.",
                "Справка", JOptionPane.INFORMATION_MESSAGE));
        helpMenu.add(aboutItem);

        bar.add(fileMenu);
        bar.add(editMenu);
        bar.add(helpMenu);
        setJMenuBar(bar);
    }

    private void appendInput() {
        String value = lineInput.getText().trim();
        if (!value.isEmpty()) {
            if (document.getDocument().getLength() > 0) document.append("\n");
            document.append(value);
            lineInput.setText("");
            lineInput.requestFocusInWindow();
        }
    }

    private void saveDocument(ActionEvent event) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Сохранить заметку");
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                Files.write(chooser.getSelectedFile().toPath(),
                        document.getText().getBytes(StandardCharsets.UTF_8));
                JOptionPane.showMessageDialog(this, "Файл сохранён.");
            } catch (IOException exception) {
                JOptionPane.showMessageDialog(this, "Не удалось сохранить файл: " + exception.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NoteEditor().setVisible(true));
    }
}
