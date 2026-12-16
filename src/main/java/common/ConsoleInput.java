package common;

import java.util.OptionalInt;
import java.util.Scanner;

public final class ConsoleInput {
    private ConsoleInput() {
    }

    public static OptionalInt readInt(Scanner input, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (!input.hasNextLine()) {
                return OptionalInt.empty();
            }
            String line = input.nextLine().strip();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return OptionalInt.of(value);
                }
            } catch (NumberFormatException exception) {
                System.out.printf("Введите целое число от %d до %d.%n", min, max);
                continue;
            }
            System.out.printf("Введите целое число от %d до %d.%n", min, max);
        }
    }
}
