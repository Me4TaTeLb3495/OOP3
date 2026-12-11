package practice15.examples;

/** Демонстрация статического вложенного, внутреннего, локального и анонимного классов. */
public class NestedClassesDemo {
    private final String ownerName = "Внешний объект";

    public static class StaticDetail {
        public String describe() {
            return "Статический вложенный класс создаётся без экземпляра внешнего класса.";
        }
    }

    public class InnerDetail {
        public String describe() {
            return "Внутренний класс видит поле внешнего объекта: " + ownerName;
        }
    }

    public void showLocalAndAnonymous() {
        class LocalDetail {
            String describe() {
                return "Локальный класс объявлен внутри метода.";
            }
        }

        LocalDetail local = new LocalDetail();
        System.out.println(local.describe());

        Runnable anonymous = new Runnable() {
            @Override
            public void run() {
                System.out.println("Этот объект создан анонимным классом.");
            }
        };
        anonymous.run();
    }

    public static void main(String[] args) {
        StaticDetail staticDetail = new StaticDetail();
        NestedClassesDemo outer = new NestedClassesDemo();
        InnerDetail innerDetail = outer.new InnerDetail();

        System.out.println(staticDetail.describe());
        System.out.println(innerDetail.describe());
        outer.showLocalAndAnonymous();
    }
}
