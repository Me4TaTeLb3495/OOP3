package practice5.task2;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;

public class TriangleFigure extends AbstractFigure {
    private final int side;

    public TriangleFigure(Color color, int x, int y, int side) {
        super(color, x, y);
        this.side = side;
    }

    @Override
    public void paint(Graphics2D graphics) {
        int[] xs = {x, x + side / 2, x + side};
        int[] ys = {y + side, y, y + side};
        graphics.setColor(color);
        graphics.fill(new Polygon(xs, ys, 3));
    }
}
