package middle.task.three;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            new Game(new Random()).play(input);
        }
    }
}
