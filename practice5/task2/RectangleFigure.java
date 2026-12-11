package practice5.task2;

import java.awt.Color;
import java.awt.Graphics2D;

public class RectangleFigure extends AbstractFigure {
    private final int width;
    private final int height;

    public RectangleFigure(Color color, int x, int y, int width, int height) {
        super(color, x, y);
        this.width = width;
        this.height = height;
    }

    @Override
    public void paint(Graphics2D graphics) {
        graphics.setColor(color);
        graphics.fillRoundRect(x, y, width, height, 12, 12);
    }
}
