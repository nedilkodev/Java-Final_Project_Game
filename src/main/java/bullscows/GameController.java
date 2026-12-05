package bullscows;

import bullscows.interfaces.GameDisplay;
import bullscows.interfaces.GameRules;
import bullscows.interfaces.Player;
import bullscows.interfaces.SecretGenerator;
import bullscows.model.GameState;
import bullscows.model.GuessResult;

/**
 * Керує ходом гри. Знає лише про інтерфейси (DIP): сам нічого не вводить,
 * не виводить і не обчислює - тільки викликає потрібні модулі по черзі.
 */
public class GameController {

    private final SecretGenerator secretGenerator;
    private final GameRules rules;
    private final Player player;
    private final GameDisplay display;

    public GameController(SecretGenerator secretGenerator, GameRules rules,
                          Player player, GameDisplay display) {
        this.secretGenerator = secretGenerator;
        this.rules = rules;
        this.player = player;
        this.display = display;
    }

    public void play() {
        display.showWelcome(rules.getSecretLength(), rules.getMaxAttempts());
        GameState state = new GameState(secretGenerator.generate(rules.getSecretLength()));

        while (rules.hasAttemptsLeft(state)) {
            display.showAttemptPrompt(state.getAttemptsUsed() + 1, rules.getMaxAttempts());
            String guess = player.getGuess();

            if (!rules.isValidGuess(guess)) {
                display.showInvalidGuess(rules.getSecretLength());
                continue; // некоректний ввід не витрачає спробу
            }

            GuessResult result = rules.evaluate(state.getSecret(), guess);
            state.registerAttempt();
            display.showFeedback(result);

            if (rules.isWin(result)) {
                display.showWin(state.getSecret(), state.getAttemptsUsed());
                return;
            }
        }
        display.showLoss(state.getSecret());
    }
}
