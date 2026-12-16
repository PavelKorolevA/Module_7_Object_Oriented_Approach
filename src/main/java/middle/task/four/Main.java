package middle.task.four;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            Frog first = new Frog("Игрок 1");
            Frog second = new Frog("Игрок 2");
            new Game(new Random()).play(input, first, second);
        }
    }
}
