package middle.task.one;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Library {
    private final List<Material> materials = new ArrayList<>();

    public void accept(Material material) {
        materials.add(material);
    }

    public Optional<Material> lend(String title) {
        for (int i = 0; i < materials.size(); i++) {
            if (materials.get(i).getTitle().equalsIgnoreCase(title.strip())) {
                return Optional.of(materials.remove(i));
            }
        }
        return Optional.empty();
    }

    public long bookCount() {
        return materials.stream().filter(Book.class::isInstance).count();
    }

    public int materialCount() {
        return materials.size();
    }
}
