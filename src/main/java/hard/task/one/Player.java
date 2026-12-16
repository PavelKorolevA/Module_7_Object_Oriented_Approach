package hard.task.one;

class Player {
    private final String name;
    private int score;

    Player(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    int getScore() {
        return score;
    }

    void addPoint() {
        score++;
    }
}
