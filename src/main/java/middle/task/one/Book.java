package middle.task.one;

public class Book extends Material {
    public Book(String title) {
        super(title);
    }

    @Override
    public String getType() {
        return "Книга";
    }
}
