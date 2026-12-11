package practice5.task1;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/** Интерактивное табло матча AC Milan — Real Madrid. */
public class MatchBoard extends JFrame {
    private int milanGoals;
    private int madridGoals;

    private final JLabel scoreLabel = new JLabel("0 : 0", SwingConstants.CENTER);
    private final JLabel scorerLabel = new JLabel("Последний гол: пока нет", SwingConstants.CENTER);
    private final JLabel winnerLabel = new JLabel("Пока ничья", SwingConstants.CENTER);

    public MatchBoard() {
        super("Футбольное табло");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));

        JLabel title = new JLabel("AC Milan  —  Real Madrid", SwingConstants.CENTER);
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(15, 8, 5, 8));
        add(title, BorderLayout.NORTH);

        scoreLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 42));
        JPanel center = new JPanel(new GridLayout(3, 1, 5, 10));
        center.setBorder(BorderFactory.createEmptyBorder(8, 24, 8, 24));
        center.add(scoreLabel);
        center.add(scorerLabel);
        center.add(winnerLabel);
        add(center, BorderLayout.CENTER);

        JButton milanButton = new JButton("Гол AC Milan");
        JButton madridButton = new JButton("Гол Real Madrid");
        milanButton.addActionListener(event -> registerGoal(true));
        madridButton.addActionListener(event -> registerGoal(false));

        JButton resetButton = new JButton("Начать заново");
        resetButton.addActionListener(event -> resetMatch());

        JPanel controls = new JPanel(new GridLayout(1, 3, 8, 8));
        controls.setBorder(BorderFactory.createEmptyBorder(5, 12, 15, 12));
        controls.add(milanButton);
        controls.add(madridButton);
        controls.add(resetButton);
        add(controls, BorderLayout.SOUTH);

        setSize(560, 300);
        setLocationRelativeTo(null);
    }

    private void registerGoal(boolean milanScored) {
        if (milanScored) {
            milanGoals++;
            scorerLabel.setText("Последний гол: AC Milan");
        } else {
            madridGoals++;
            scorerLabel.setText("Последний гол: Real Madrid");
        }
        refreshLabels();
    }

    private void refreshLabels() {
        scoreLabel.setText(milanGoals + " : " + madridGoals);
        if (milanGoals == madridGoals) {
            winnerLabel.setText("Пока ничья");
        } else if (milanGoals > madridGoals) {
            winnerLabel.setText("Ведёт AC Milan");
        } else {
            winnerLabel.setText("Ведёт Real Madrid");
        }
    }

    private void resetMatch() {
        milanGoals = 0;
        madridGoals = 0;
        scorerLabel.setText("Последний гол: пока нет");
        refreshLabels();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MatchBoard().setVisible(true));
    }
}
