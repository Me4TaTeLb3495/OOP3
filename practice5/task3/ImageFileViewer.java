package practice5.task3;

import java.awt.BorderLayout;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/** Открывает изображение, путь к которому передан аргументом командной строки. */
public class ImageFileViewer extends JFrame {
    private ImageFileViewer(File imageFile) throws IOException {
        super("Просмотр изображения — " + imageFile.getName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Image loaded = ImageIO.read(imageFile);
        if (loaded == null) {
            throw new IOException("Файл не является изображением поддерживаемого формата.");
        }

        JLabel picture = new JLabel(new ImageIcon(loaded), SwingConstants.CENTER);
        add(new JScrollPane(picture), BorderLayout.CENTER);
        setSize(850, 620);
        setLocationRelativeTo(null);
    }

    private static File chooseImage() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Выберите изображение");
        return chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION
                ? chooser.getSelectedFile() : null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            File source = args.length > 0 ? new File(args[0]) : chooseImage();
            if (source == null) return;
            if (!source.isFile()) {
                JOptionPane.showMessageDialog(null,
                        "Файл не найден:\n" + source.getAbsolutePath(),
                        "Ошибка открытия", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                new ImageFileViewer(source).setVisible(true);
            } catch (IOException exception) {
                JOptionPane.showMessageDialog(null, exception.getMessage(),
                        "Не удалось открыть изображение", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
