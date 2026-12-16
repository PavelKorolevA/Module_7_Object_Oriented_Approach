package hard.task.one;

import java.io.Console;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            String secret = readSecret(input);
            if (secret != null) {
                new Game().play(input, secret);
            }
        }
    }

    private static String readSecret(Scanner input) {
        Console console = System.console();
        while (true) {
            String line;
            if (console == null) {
                System.out.print("Игрок 1, введите слово. Игрок 2, отвернитесь: ");
                if (!input.hasNextLine()) {
                    return null;
                }
                line = input.nextLine();
            } else {
                char[] characters = console.readPassword("Игрок 1, введите слово: ");
                if (characters == null) {
                    return null;
                }
                line = new String(characters);
                Arrays.fill(characters, '\0');
            }
            String word = Game.normalize(line);
            if (!word.isEmpty() && word.chars().allMatch(Character::isLetter)) {
                if (console == null) {
                    System.out.print("\n".repeat(35));
                }
                return word;
            }
            System.out.println("Введите одно слово без пробелов и цифр.");
        }
    }
}
