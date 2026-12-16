package middle.task.four;

public class Frog {
    private final String playerName;
    private int jumpCount;

    public Frog(String playerName) {
        this.playerName = playerName;
    }

    public void jump(int count) {
        jumpCount += count;
    }

    public int getJumpCount() {
        return jumpCount;
    }

    public String getPlayerName() {
        return playerName;
    }
}
