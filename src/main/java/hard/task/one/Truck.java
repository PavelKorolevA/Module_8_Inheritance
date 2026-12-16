package hard.task.one;

import java.math.BigDecimal;

public class Truck extends Vehicle {
    public Truck(String model, BigDecimal price) {
        super(model, price);
    }

    @Override
    public String getType() {
        return "Грузовик";
    }
}
