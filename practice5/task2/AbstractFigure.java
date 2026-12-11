package practice5.task2;

import java.awt.Color;
import java.awt.Graphics2D;

/** Общая основа фигур: цвет и координаты задаются при создании объекта. */
public abstract class AbstractFigure {
    protected final Color color;
    protected final int x;
    protected final int y;

    protected AbstractFigure(Color color, int x, int y) {
        this.color = color;
        this.x = x;
        this.y = y;
    }

    public abstract void paint(Graphics2D graphics);
}
