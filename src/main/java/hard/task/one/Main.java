package hard.task.one;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Dealership dealership = new Dealership();
        dealership.receive(new Car("Лада Гранта", new BigDecimal("1100000")));
        dealership.receive(new Tractor("Беларус 82", new BigDecimal("2900000")));
        dealership.receive(new Truck("КамАЗ 54901", new BigDecimal("8400000")));

        showInventory(dealership);
        sell(dealership, "Беларус 82");
        sell(dealership, "Беларус 82");
        sell(dealership, "КамАЗ 54901");
        showInventory(dealership);
    }

    private static void sell(Dealership dealership, String model) {
        dealership.sell(model).ifPresentOrElse(
                vehicle -> System.out.println("Продано: " + vehicle),
                () -> System.out.println("В наличии нет модели «" + model + "».")
        );
    }

    private static void showInventory(Dealership dealership) {
        System.out.println("Машины в наличии:");
        dealership.getInventory().forEach(System.out::println);
        dealership.mostExpensive().ifPresent(vehicle -> System.out.println("Самый дорогой: " + vehicle));
        dealership.leastExpensive().ifPresent(vehicle -> System.out.println("Самый дешёвый: " + vehicle));
    }
}
