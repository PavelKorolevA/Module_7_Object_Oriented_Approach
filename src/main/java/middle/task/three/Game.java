package middle.task.three;

import common.ConsoleInput;

import java.util.Random;
import java.util.Scanner;

public class Game {
    private final Random random;

    public Game(Random random) {
        this.random = random;
    }

    public void play(Scanner input) {
        Move[] moves = Move.values();
        var choice = ConsoleInput.readInt(input, "0 — камень, 1 — ножницы, 2 — бумага: ", 0, moves.length - 1);
        if (choice.isEmpty()) {
            return;
        }

        Move player = moves[choice.getAsInt()];
        Move computer = moves[random.nextInt(moves.length)];
        System.out.println("Компьютер выбрал: " + computer.label());
        if (player == computer) {
            System.out.println("Ничья.");
        } else if (player.beats(computer)) {
            System.out.println("Вы победили!");
        } else {
            System.out.println("Компьютер победил.");
        }
    }
}
