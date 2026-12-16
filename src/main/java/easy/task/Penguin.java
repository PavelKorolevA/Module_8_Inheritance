package easy.task;

public class Penguin extends Animal {
    public Penguin() {
        super("Пингвин");
    }

    @Override
    public void walk() {
        System.out.println("Пингвин идёт вперевалку.");
    }

    @Override
    public void say() {
        System.out.println("Пингвин издаёт громкий крик.");
    }
}
