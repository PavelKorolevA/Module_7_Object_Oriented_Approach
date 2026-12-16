package middle.task.one;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            new Thimble(new Random()).play(input, new Player());
        }
    }
}
