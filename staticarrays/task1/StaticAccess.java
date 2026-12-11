package staticarrays.task1;

/** Проверка допустимого обращения к полям и методам экземпляра и класса. */
public class StaticAccess {
    int instanceNumber = 14;
    static String sharedText = "Общее поле класса";

    void instanceAction() {
        System.out.println("Вызван метод экземпляра");
    }

    static void sharedAction() {
        System.out.println("Вызван статический метод");
    }

    public static void main(String[] args) {
        StaticAccess item = new StaticAccess();

        // Допустимые обращения: поле/метод экземпляра через объект.
        System.out.println("Поле объекта: " + item.instanceNumber);
        item.instanceAction();

        // Статические члены корректнее вызывать через имя класса.
        System.out.println("Общее поле: " + StaticAccess.sharedText);
        StaticAccess.sharedAction();

        // Вызов статических членов через объект тоже допустим синтаксически,
        // но для ясности кода обычно используют имя класса.
        System.out.println("То же поле через объект: " + item.sharedText);
        item.sharedAction();

        // Эти варианты не компилируются:
        // StaticAccess.instanceNumber — нет ссылки на экземпляр.
        // StaticAccess.instanceAction() — метод требует объект.
    }
}
