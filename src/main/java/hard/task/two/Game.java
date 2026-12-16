package hard.task.two;

import common.ConsoleInput;

import java.util.Random;
import java.util.Scanner;

public class Game {
    private final Random random;

    public Game(Random random) {
        this.random = random;
    }

    public void play(Scanner input) {
        Player player = new Player();
        Player computer = new Player();
        while (player.cardsLeft() > 0) {
            int computerChoice = random.nextInt(computer.cardsLeft());
            for (int i = 0; i < player.cardsLeft(); i++) {
                System.out.printf("%d — %s%n", i + 1, player.cardAt(i).label());
            }
            var choice = ConsoleInput.readInt(input, "Выберите карту: ", 1, player.cardsLeft());
            if (choice.isEmpty()) {
                return;
            }

            Card playerCard = player.playCard(choice.getAsInt() - 1);
            Card computerCard = computer.playCard(computerChoice);
            System.out.println("Компьютер выбрал: " + computerCard.label());
            if (playerCard.beats(computerCard)) {
                player.addPoint();
                System.out.println("Вы выиграли раунд.");
            } else if (computerCard.beats(playerCard)) {
                computer.addPoint();
                System.out.println("Компьютер выиграл раунд.");
            } else {
                System.out.println("Ничья в раунде.");
            }
        }

        System.out.printf("Счёт: игрок — %d, компьютер — %d.%n", player.getScore(), computer.getScore());
        if (player.getScore() == computer.getScore()) {
            System.out.println("Ничья.");
        } else {
            System.out.println(player.getScore() > computer.getScore() ? "Вы победили!" : "Компьютер победил.");
        }
    }
}
