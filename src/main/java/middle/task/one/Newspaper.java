package middle.task.one;

public class Newspaper extends Material {
    public Newspaper(String title) {
        super(title);
    }

    @Override
    public String getType() {
        return "Газета";
    }
}
