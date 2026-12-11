package staticarrays.task2;

/** Пример выбора static для методов и обычного поля экземпляра. */
public class ModifiersTask {
    private int count;

    public int getCount() {
        return count;
    }

    public static int factorial(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Факториал отрицательного числа не определён");
        }
        int value = 1;
        for (int i = 2; i <= number; i++) {
            value = Math.multiplyExact(value, i);
        }
        return value;
    }

    public static void main(String[] args) {
        ModifiersTask sample = new ModifiersTask();
        System.out.println("Значение счётчика: " + sample.getCount());
        System.out.println("6! = " + factorial(6));
    }
}
