package easy.task;

public class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void walk() {
        System.out.println("Собака бежит.");
    }

    @Override
    public void say() {
        System.out.println("Собака лает.");
    }
}
