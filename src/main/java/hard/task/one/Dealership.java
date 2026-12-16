package hard.task.one;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Dealership {
    private final List<Vehicle> inventory = new ArrayList<>();

    public void receive(Vehicle vehicle) {
        inventory.add(vehicle);
    }

    public Optional<Vehicle> sell(String model) {
        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i).getModel().equalsIgnoreCase(model.strip())) {
                return Optional.of(inventory.remove(i));
            }
        }
        return Optional.empty();
    }

    public List<Vehicle> getInventory() {
        return List.copyOf(inventory);
    }

    public Optional<Vehicle> mostExpensive() {
        return inventory.stream().max(Comparator.comparing(Vehicle::getPrice));
    }

    public Optional<Vehicle> leastExpensive() {
        return inventory.stream().min(Comparator.comparing(Vehicle::getPrice));
    }
}
