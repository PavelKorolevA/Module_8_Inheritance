package easy.task;

public class Giraffe extends Animal {
    public Giraffe() {
        super("Жираф");
    }

    @Override
    public void walk() {
        System.out.println("Жираф шагает на длинных ногах.");
    }

    @Override
    public void say() {
        System.out.println("Жираф тихо фыркает.");
    }
}
