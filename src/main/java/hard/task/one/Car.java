package hard.task.one;

import java.math.BigDecimal;

public class Car extends Vehicle {
    public Car(String model, BigDecimal price) {
        super(model, price);
    }

    @Override
    public String getType() {
        return "Легковой автомобиль";
    }
}
