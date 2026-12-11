package staticarrays.task4;

import java.util.Date;

/** Массив ссылок нужно заполнить объектами до обращения к элементам. */
public class DateArrayCheck {
    public static void main(String[] args) {
        Date[] calendar = new Date[10];

        // После new Date[10] все десять ссылок равны null.
        // Создаём даты перед вызовом методов и выводом значений.
        for (int index = 0; index < calendar.length; index++) {
            calendar[index] = new Date();
        }

        System.out.println("Первый элемент: " + calendar[0]);
        System.out.println("Строковое представление: " + calendar[0].toString());
        System.out.println("Количество созданных объектов Date: " + calendar.length);
    }
}
