package middle.task.three;

public class Swimming extends Exercises {
    public Swimming() {
        super("Плавание");
    }

    @Override
    public double caloriesPerMinute() {
        return 8;
    }
}
