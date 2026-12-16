package middle.task.two;

import java.util.ArrayList;
import java.util.List;

public class Fridge {
    private final int capacity;
    private final List<Product> products = new ArrayList<>();
    private int usedVolume;

    public Fridge(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть положительной.");
        }
        this.capacity = capacity;
    }

    public boolean put(Product product) {
        if (product.getVolume() > remainingVolume()) {
            return false;
        }
        products.add(product);
        usedVolume += product.getVolume();
        return true;
    }

    public int remainingVolume() {
        return capacity - usedVolume;
    }

    public int productCount() {
        return products.size();
    }
}
