package middle.task.one;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        receive(library, new Book("Робинзон Крузо"));
        receive(library, new Newspaper("Новости"));
        receive(library, new Magazine("Наука и жизнь"));
        receive(library, new ResearchPaper("Модели наследования"));
        showInventory(library);

        lend(library, "Робинзон Крузо");
        lend(library, "Робинзон Крузо");
        showInventory(library);

        receive(library, new Book("Робинзон Крузо"));
        showInventory(library);
    }

    private static void receive(Library library, Material material) {
        library.accept(material);
        System.out.printf("%s «%s» теперь доступна для выдачи.%n", material.getType(), material.getTitle());
    }

    private static void lend(Library library, String title) {
        library.lend(title).ifPresentOrElse(
                material -> System.out.println("Выдано: " + material.getTitle()),
                () -> System.out.println("Сейчас в библиотеке нет материала «" + title + "».")
        );
    }

    private static void showInventory(Library library) {
        System.out.printf("В наличии книг: %d. Всего материалов: %d.%n", library.bookCount(), library.materialCount());
    }
}
