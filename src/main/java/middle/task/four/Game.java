package middle.task.four;

import java.util.Random;
import java.util.Scanner;

public class Game {
    private static final int WINNING_JUMPS = 30;

    private final Random random;

    public Game(Random random) {
        this.random = random;
    }

    public void play(Scanner input, Frog first, Frog second) {
        Frog current = first;
        while (true) {
            System.out.print(current.getPlayerName() + ", нажмите Enter, чтобы бросить кость: ");
            if (!input.hasNextLine()) {
                return;
            }
            input.nextLine();
            int jumps = random.nextInt(6) + 1;
            current.jump(jumps);
            System.out.printf("Выпало %d. Всего прыжков: %d.%n", jumps, current.getJumpCount());
            if (current.getJumpCount() >= WINNING_JUMPS) {
                System.out.println("Победитель: " + current.getPlayerName());
                return;
            }
            current = current == first ? second : first;
        }
    }
}
