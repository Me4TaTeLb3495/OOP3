package practice5.task4;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.BorderLayout;

/** Анимация космического корабля, собранная из последовательности кадров. */
public class FrameAnimation extends JFrame {
    private static final int FRAME_WIDTH = 640;
    private static final int FRAME_HEIGHT = 360;
    private static final int FRAME_COUNT = 12;

    private final ImageIcon[] frames = new ImageIcon[FRAME_COUNT];
    private final JLabel imageLabel = new JLabel();
    private int frameIndex;
    private final Timer timer;

    public FrameAnimation() {
        super("Покадровая анимация");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        createFrames();

        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setIcon(frames[0]);
        add(imageLabel, BorderLayout.CENTER);

        timer = new Timer(110, event -> showNextFrame());
        JButton pauseButton = new JButton("Пауза");
        pauseButton.addActionListener(event -> {
            if (timer.isRunning()) {
                timer.stop();
                pauseButton.setText("Продолжить");
            } else {
                timer.start();
                pauseButton.setText("Пауза");
            }
        });
        JPanel controls = new JPanel();
        controls.add(pauseButton);
        add(controls, BorderLayout.SOUTH);

        timer.start();
        pack();
        setLocationRelativeTo(null);
    }

    private void createFrames() {
        for (int i = 0; i < frames.length; i++) {
            frames[i] = new ImageIcon(renderFrame(i));
        }
    }

    private BufferedImage renderFrame(int position) {
        BufferedImage frame = new BufferedImage(
                FRAME_WIDTH, FRAME_HEIGHT, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = frame.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(10, 17, 43));
        g.fillRect(0, 0, FRAME_WIDTH, FRAME_HEIGHT);

        // Звёзды остаются на тех же местах во всех кадрах.
        g.setColor(new Color(235, 239, 255));
        for (int i = 0; i < 55; i++) {
            int starX = (i * 97 + 31) % FRAME_WIDTH;
            int starY = (i * 53 + 19) % FRAME_HEIGHT;
            int diameter = (i % 5 == 0) ? 3 : 2;
            g.fillOval(starX, starY, diameter, diameter);
        }

        int shipX = 45 + position * 43;
        int shipY = 170 + (int) (Math.sin(position * Math.PI / 3.0) * 36);

        // След за кораблём немного меняется от кадра к кадру.
        g.setColor(new Color(255, 142, 65, 170));
        int flameLength = 28 + (position % 3) * 7;
        g.fillOval(shipX - flameLength, shipY + 13, flameLength, 15);
        g.setColor(new Color(255, 218, 112));
        g.fillOval(shipX - flameLength + 5, shipY + 17, flameLength - 10, 7);

        // Корпус, иллюминатор и крылья корабля.
        g.setColor(new Color(205, 217, 231));
        g.fillRoundRect(shipX, shipY, 92, 40, 20, 20);
        g.setColor(new Color(78, 157, 213));
        g.fillOval(shipX + 34, shipY + 8, 24, 24);
        g.setColor(new Color(240, 93, 85));
        g.fillPolygon(new int[]{shipX + 15, shipX + 2, shipX + 22},
                new int[]{shipY + 5, shipY - 15, shipY + 20}, 3);
        g.fillPolygon(new int[]{shipX + 15, shipX + 2, shipX + 22},
                new int[]{shipY + 35, shipY + 55, shipY + 20}, 3);
        g.setColor(new Color(130, 192, 230));
        g.setStroke(new BasicStroke(2f));
        g.drawRoundRect(shipX, shipY, 92, 40, 20, 20);

        g.setColor(new Color(208, 221, 255));
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        g.drawString("Кадр " + (position + 1) + " / " + FRAME_COUNT, 18, 30);
        g.dispose();
        return frame;
    }

    private void showNextFrame() {
        frameIndex = (frameIndex + 1) % frames.length;
        imageLabel.setIcon(frames[frameIndex]);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrameAnimation().setVisible(true));
    }
}
