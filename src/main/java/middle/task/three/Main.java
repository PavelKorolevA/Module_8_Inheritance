package middle.task.three;

import java.util.OptionalInt;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Exercises[] exercises = {new Running(), new JumpRope(), new Swimming()};
        try (Scanner input = new Scanner(System.in)) {
            for (int i = 0; i < exercises.length; i++) {
                System.out.printf("%d — %s%n", i + 1, exercises[i].getName());
            }
            var choice = readInt(input, "Выберите упражнение: ", exercises.length);
            if (choice.isEmpty()) {
                return;
            }
            var minutes = readInt(input, "Введите продолжительность в минутах: ", Integer.MAX_VALUE);
            if (minutes.isEmpty()) {
                return;
            }
            double calories = exercises[choice.getAsInt() - 1].calculateCalories(minutes.getAsInt());
            System.out.printf("Примерный расход по учебной формуле: %.1f ккал.%n", calories);
        }
    }

    private static OptionalInt readInt(Scanner input, String prompt, int max) {
        while (true) {
            System.out.print(prompt);
            if (!input.hasNextLine()) {
                return OptionalInt.empty();
            }
            try {
                int value = Integer.parseInt(input.nextLine().strip());
                if (value >= 1 && value <= max) {
                    return OptionalInt.of(value);
                }
            } catch (NumberFormatException exception) {
                System.out.println("Введите целое число.");
                continue;
            }
            System.out.println("Число вне допустимого диапазона.");
        }
    }
}
