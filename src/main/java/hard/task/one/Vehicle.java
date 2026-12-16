package hard.task.one;

import java.math.BigDecimal;

public abstract class Vehicle {
    private final String model;
    private final BigDecimal price;

    protected Vehicle(String model, BigDecimal price) {
        if (price.signum() <= 0) {
            throw new IllegalArgumentException("Цена должна быть положительной.");
        }
        this.model = model;
        this.price = price;
    }

    public final String getModel() {
        return model;
    }

    public final BigDecimal getPrice() {
        return price;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return getType() + " «" + model + "» — " + price.toPlainString() + " руб.";
    }
}
