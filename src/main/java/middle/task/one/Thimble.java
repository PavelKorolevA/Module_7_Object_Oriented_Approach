package middle.task.one;

import common.ConsoleInput;

import java.util.Random;
import java.util.Scanner;

public class Thimble {
    private static final int CUPS = 3;
    private static final int WINS_TO_FINISH = 3;

    private final Random random;

    public Thimble(Random random) {
        this.random = random;
    }

    public void play(Scanner input, Player player) {
        while (player.getWinCounter() < WINS_TO_FINISH) {
            int hiddenCup = random.nextInt(CUPS) + 1;
            var guess = ConsoleInput.readInt(input, "Введите номер напёрстка (1–3): ", 1, CUPS);
            if (guess.isEmpty()) {
                return;
            }

            if (guess.getAsInt() == hiddenCup) {
                player.increaseWinCounter();
                System.out.println("Вы угадали, получите балл!");
            } else {
                System.out.println("Монетка была под напёрстком №" + hiddenCup);
            }
            System.out.println("Ваш результат: " + player.getWinCounter());
        }
        System.out.println("Вы выиграли!");
    }
}
