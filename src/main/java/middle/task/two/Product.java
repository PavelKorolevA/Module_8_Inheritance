package middle.task.two;

public abstract class Product {
    private final String name;
    private final int volume;

    protected Product(String name, int volume) {
        if (volume <= 0) {
            throw new IllegalArgumentException("Объём продукта должен быть положительным.");
        }
        this.name = name;
        this.volume = volume;
    }

    public final String getName() {
        return name;
    }

    public final int getVolume() {
        return volume;
    }
}
