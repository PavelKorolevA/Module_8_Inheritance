package middle.task.one;

public abstract class Material {
    private final String title;

    protected Material(String title) {
        this.title = title;
    }

    public final String getTitle() {
        return title;
    }

    public abstract String getType();
}
