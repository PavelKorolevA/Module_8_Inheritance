package easy.task;

public abstract class Animal {
    private final String name;

    protected Animal(String name) {
        this.name = name;
    }

    public final String getName() {
        return name;
    }

    public abstract void walk();
    public abstract void say();
}
