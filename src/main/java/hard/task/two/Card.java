package hard.task.two;

enum Card {
    ROCK("камень"),
    SCISSORS("ножницы"),
    PAPER("бумага"),
    WELL("колодец");

    private final String label;

    Card(String label) {
        this.label = label;
    }

    boolean beats(Card other) {
        return switch (this) {
            case ROCK -> other == SCISSORS;
            case SCISSORS -> other == PAPER;
            case PAPER -> other == ROCK || other == WELL;
            case WELL -> other == SCISSORS || other == ROCK;
        };
    }

    String label() {
        return label;
    }
}
