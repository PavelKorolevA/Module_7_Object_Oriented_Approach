package hard.task.two;

import java.util.ArrayList;
import java.util.List;

class Player {
    private final List<Card> hand = new ArrayList<>(List.of(Card.values()));
    private int score;

    int cardsLeft() {
        return hand.size();
    }

    Card cardAt(int index) {
        return hand.get(index);
    }

    Card playCard(int index) {
        return hand.remove(index);
    }

    int getScore() {
        return score;
    }

    void addPoint() {
        score++;
    }
}
