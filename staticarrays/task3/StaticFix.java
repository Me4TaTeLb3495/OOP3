package staticarrays.task3;

/** Исправленный пример: нестатические методы и поле вызываются через объект. */
public class StaticFix {
    private final CircleData circle = new CircleData(4.5);

    public void methodOne() {
        methodTwo();
    }

    public void methodTwo() {
        System.out.printf("Площадь круга: %.2f%n", circle.area());
    }

    public static void main(String[] args) {
        StaticFix application = new StaticFix();
        application.methodOne();
    }

    private static class CircleData {
        private final double radius;

        private CircleData(double radius) {
            this.radius = radius;
        }

        private double area() {
            return Math.PI * radius * radius;
        }
    }
}
