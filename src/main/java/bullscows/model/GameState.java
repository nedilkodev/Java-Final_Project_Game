package bullscows.model;

/**
 * Стан поточної гри: секретне число і кількість використаних спроб.
 */
public class GameState {

    private final String secret;
    private int attemptsUsed;

    public GameState(String secret) {
        this.secret = secret;
    }

    public String getSecret() {
        return secret;
    }

    public int getAttemptsUsed() {
        return attemptsUsed;
    }

    public void registerAttempt() {
        attemptsUsed++;
    }
}
