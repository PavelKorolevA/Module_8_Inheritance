package easy.task;

public class Tiger extends Animal {
    public Tiger() {
        super("Тигр");
    }

    @Override
    public void walk() {
        System.out.println("Тигр крадётся.");
    }

    @Override
    public void say() {
        System.out.println("Тигр рычит.");
    }
}
