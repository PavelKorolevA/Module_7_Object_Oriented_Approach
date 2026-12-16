package hard.task.one;

import java.util.Locale;
import java.util.Scanner;

public class Game {
    public void play(Scanner input, String secret) {
        Player author = new Player("Игрок 1");
        Player guesser = new Player("Игрок 2");
        Hangman hangman = new Hangman(secret);
        System.out.println(hangman.drawing());
        while (!hangman.isWordGuessed() && !hangman.isLost()) {
            System.out.println("Слово: " + hangman.maskedWord());
            System.out.print(guesser.getName() + ", введите букву: ");
            if (!input.hasNextLine()) {
                return;
            }
            String guess = normalize(input.nextLine());
            if (guess.length() != 1 || !Character.isLetter(guess.charAt(0))) {
                System.out.println("Нужна одна буква.");
                continue;
            }
            switch (hangman.guess(guess.charAt(0))) {
                case HIT -> System.out.println("В слове есть эта буква.");
                case MISS -> System.out.println(hangman.drawing());
                case REPEAT -> System.out.println("Эта буква уже проверялась.");
            }
        }

        Player winner = hangman.isWordGuessed() ? guesser : author;
        winner.addPoint();
        System.out.println("Слово: " + secret);
        System.out.println("Победитель: " + winner.getName());
        System.out.printf("Счёт: %s — %d, %s — %d.%n",
                author.getName(), author.getScore(), guesser.getName(), guesser.getScore());
    }

    static String normalize(String text) {
        return text.strip().toLowerCase(Locale.ROOT);
    }
}
