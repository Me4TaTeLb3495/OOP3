package staticarrays.task5;

/** Круг сравнивается с другими кругами по площади. */
public final class Circle implements Comparable<Circle> {
    private final double radius;

    public Circle(double radius) {
        if (!Double.isFinite(radius) || radius < 0) {
            throw new IllegalArgumentException("Радиус должен быть конечным неотрицательным числом");
        }
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public int compareTo(Circle other) {
        return Double.compare(getArea(), other.getArea());
    }
}
