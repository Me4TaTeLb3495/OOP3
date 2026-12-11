package practice5.task2;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/** Рисует двадцать фигур, созданных со случайными цветами и координатами. */
public class ShapesGallery extends JPanel {
    private static final int FIGURE_COUNT = 20;
    private final AbstractFigure[] figures = new AbstractFigure[FIGURE_COUNT];

    public ShapesGallery() {
        setPreferredSize(new Dimension(700, 470));
        setBackground(new Color(246, 247, 250));
        createFigures();
    }

    private void createFigures() {
        Random random = new Random();
        for (int i = 0; i < figures.length; i++) {
            Color color = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
            int size = 25 + random.nextInt(55);
            int x = 10 + random.nextInt(672 - size);
            int y = 10 + random.nextInt(450 - size);
            switch (random.nextInt(3)) {
                case 0:
                    figures[i] = new CircleFigure(color, x, y, size);
                    break;
                case 1:
                    figures[i] = new RectangleFigure(color, x, y, size + 8, size / 2 + 12);
                    break;
                default:
                    figures[i] = new TriangleFigure(color, x, y, size);
                    break;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D canvas = (Graphics2D) graphics.create();
        for (AbstractFigure figure : figures) {
            figure.paint(canvas);
        }
        canvas.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Галерея случайных фигур");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new ShapesGallery());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
