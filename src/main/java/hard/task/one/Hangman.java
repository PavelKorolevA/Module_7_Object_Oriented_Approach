package hard.task.one;

import java.util.HashSet;
import java.util.Set;

public class Hangman {
    private static final String[] STAGES = {
            " +---+\n     |\n     |\n     |\n======",
            " +---+\n O   |\n     |\n     |\n======",
            " +---+\n O   |\n |   |\n     |\n======",
            " +---+\n O   |\n/|   |\n     |\n======",
            " +---+\n O   |\n/|\\  |\n     |\n======",
            " +---+\n O   |\n/|\\  |\n/    |\n======",
            " +---+\n O   |\n/|\\  |\n/ \\  |\n======"
    };

    private final String word;
    private final Set<Character> guesses = new HashSet<>();
    private int misses;

    public Hangman(String word) {
        this.word = word;
    }

    public enum GuessResult {
        HIT, MISS, REPEAT
    }

    public GuessResult guess(char letter) {
        if (!guesses.add(letter)) {
            return GuessResult.REPEAT;
        }
        if (word.indexOf(letter) >= 0) {
            return GuessResult.HIT;
        }
        misses++;
        return GuessResult.MISS;
    }

    public String maskedWord() {
        StringBuilder result = new StringBuilder();
        for (char letter : word.toCharArray()) {
            result.append(guesses.contains(letter) ? letter : '*');
        }
        return result.toString();
    }

    public boolean isWordGuessed() {
        return word.equals(maskedWord());
    }

    public boolean isLost() {
        return misses >= STAGES.length - 1;
    }

    public String drawing() {
        return STAGES[misses];
    }
}
