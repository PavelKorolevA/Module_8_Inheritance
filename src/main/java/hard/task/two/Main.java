package hard.task.two;

public class Main {
    interface B {
        default void print() {
            System.out.println("Я интерфейс B");
        }
    }

    interface C {
        default void print() {
            System.out.println("Я интерфейс C");
        }
    }

    interface A extends B, C {
        @Override
        default void print() {
            B.super.print();
        }
    }

    static class AImpl implements A {
    }

    public static void main(String[] args) {
        AImpl aImpl = new AImpl();
        aImpl.print();
    }
}
