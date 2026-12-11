package staticarrays.task6;

import java.util.Random;

/** Замеряет время сортировки выбором для 100 000 случайных целых чисел. */
public class SelectionSortTiming {
    private static final int ARRAY_SIZE = 100_000;

    public static void main(String[] args) {
        int[] values = new int[ARRAY_SIZE];
        Random generator = new Random();
        for (int i = 0; i < values.length; i++) {
            values[i] = generator.nextInt(1_000_000);
        }

        StopWatch stopwatch = new StopWatch();
        stopwatch.start();
        selectionSort(values);
        stopwatch.stop();

        System.out.println("Элементов отсортировано: " + values.length);
        System.out.println("Первый элемент: " + values[0]);
        System.out.println("Последний элемент: " + values[values.length - 1]);
        System.out.println("Время сортировки выбором: " + stopwatch.getElapsedTime() + " мс");
    }

    private static void selectionSort(int[] array) {
        for (int left = 0; left < array.length - 1; left++) {
            int smallestIndex = left;
            for (int cursor = left + 1; cursor < array.length; cursor++) {
                if (array[cursor] < array[smallestIndex]) {
                    smallestIndex = cursor;
                }
            }
            if (smallestIndex != left) {
                int saved = array[left];
                array[left] = array[smallestIndex];
                array[smallestIndex] = saved;
            }
        }
    }
}
