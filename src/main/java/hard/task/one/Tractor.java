package hard.task.one;

import java.math.BigDecimal;

public class Tractor extends Vehicle {
    public Tractor(String model, BigDecimal price) {
        super(model, price);
    }

    @Override
    public String getType() {
        return "Трактор";
    }
}
