package middle.task.three;

enum Move {
    ROCK("камень"),
    SCISSORS("ножницы"),
    PAPER("бумага");

    private final String label;

    Move(String label) {
        this.label = label;
    }

    boolean beats(Move other) {
        return switch (this) {
            case ROCK -> other == SCISSORS;
            case SCISSORS -> other == PAPER;
            case PAPER -> other == ROCK;
        };
    }

    String label() {
        return label;
    }
}
