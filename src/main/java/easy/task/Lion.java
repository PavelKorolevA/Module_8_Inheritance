package easy.task;

public class Lion extends Animal {
    public Lion() {
        super("Лев");
    }

    @Override
    public void walk() {
        System.out.println("Лев ступает мягко.");
    }

    @Override
    public void say() {
        System.out.println("Лев рычит.");
    }
}
