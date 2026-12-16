package middle.task.two;

import common.ConsoleInput;

import java.util.Random;
import java.util.Scanner;

public class Game {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 10;
    private static final int LIMITED_MODE_ATTEMPTS = 3;

    private final Random random;

    public Game(Random random) {
        this.random = random;
    }

    public void play(Scanner input) {
        var mode = ConsoleInput.readInt(input,
                "1 — без ограничения, 2 — три попытки: ", 1, 2);
        if (mode.isEmpty()) {
            return;
        }

        boolean limited = mode.getAsInt() == 2;
        int target = random.nextInt(MAX_NUMBER) + MIN_NUMBER;
        int attemptsLeft = LIMITED_MODE_ATTEMPTS;
        while (!limited || attemptsLeft > 0) {
            var guess = ConsoleInput.readInt(input, "Угадайте число от 1 до 10: ", MIN_NUMBER, MAX_NUMBER);
            if (guess.isEmpty()) {
                return;
            }
            int value = guess.getAsInt();
            if (value == target) {
                System.out.println("Вы угадали!");
                return;
            }
            System.out.println(target > value ? "Загаданное число больше." : "Загаданное число меньше.");
            if (limited) {
                attemptsLeft--;
                System.out.println("Осталось попыток: " + attemptsLeft);
            }
        }
        System.out.println("Попытки закончились. Загаданное число: " + target);
    }
}
