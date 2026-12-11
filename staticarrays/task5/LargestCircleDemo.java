package staticarrays.task5;

import java.util.Arrays;

/** Создание массива кругов и поиск круга с максимальной площадью. */
public class LargestCircleDemo {
    public static void main(String[] args) {
        Circle[] set = {
                new Circle(1.8),
                new Circle(4.2),
                new Circle(2.6),
                new Circle(5.1),
                new Circle(3.4)
        };

        Circle largest = Arrays.stream(set).max(Circle::compareTo).orElseThrow();
        for (int i = 0; i < set.length; i++) {
            System.out.printf("Круг %d: радиус %.1f, площадь %.2f%n",
                    i + 1, set[i].getRadius(), set[i].getArea());
        }
        System.out.printf("Максимум: радиус %.1f, площадь %.2f%n",
                largest.getRadius(), largest.getArea());
    }
}
