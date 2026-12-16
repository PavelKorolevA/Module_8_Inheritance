package middle.task.two;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Fridge fridge = new Fridge(100);
        List<Product> products = new ArrayList<>(List.of(
                new Bread(50), new Sausage(25), new Cheese(15),
                new Milk(20), new Bread(30), new Cheese(10)
        ));
        products.sort(Comparator.comparingInt(Product::getVolume));
        for (Product product : products) {
            if (!fridge.put(product)) {
                System.out.println("Объём холодильника превышен. Не поместился продукт: " + product.getName());
                break;
            }
            System.out.printf("Добавлено: %s (%d).%n", product.getName(), product.getVolume());
        }
        System.out.printf("Поместилось продуктов: %d. Свободный объём: %d.%n",
                fridge.productCount(), fridge.remainingVolume());
    }
}
