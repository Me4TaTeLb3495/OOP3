package practice5.task2;

import java.awt.Color;
import java.awt.Graphics2D;

public class CircleFigure extends AbstractFigure {
    private final int diameter;

    public CircleFigure(Color color, int x, int y, int diameter) {
        super(color, x, y);
        this.diameter = diameter;
    }

    @Override
    public void paint(Graphics2D graphics) {
        graphics.setColor(color);
        graphics.fillOval(x, y, diameter, diameter);
    }
}
