package easy.task;

public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo();
        for (Animal animal : new Animal[]{new Lion(), new Tiger(), new Giraffe(), new Penguin(), new Dog("Шарик")}) {
            zoo.add(animal);
        }
        zoo.showAnimals();
    }
}
