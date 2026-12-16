package middle.task.one;

public class Magazine extends Material {
    public Magazine(String title) {
        super(title);
    }

    @Override
    public String getType() {
        return "Журнал";
    }
}
