package middle.task.three;

public abstract class Exercises {
    private final String name;

    protected Exercises(String name) {
        this.name = name;
    }

    public final String getName() {
        return name;
    }

    public abstract double caloriesPerMinute();

    public final double calculateCalories(int minutes) {
        if (minutes <= 0) {
            throw new IllegalArgumentException("Продолжительность должна быть положительной.");
        }
        return caloriesPerMinute() * minutes;
    }
}
