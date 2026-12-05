package bullscows.interfaces;

import bullscows.model.GuessResult;

/**
 * Виведення повідомлень гравцеві. Нічого не читає і не вирішує.
 */
public interface GameDisplay {

    void showWelcome(int secretLength, int maxAttempts);

    void showAttemptPrompt(int attempt, int maxAttempts);

    void showInvalidGuess(int secretLength);

    void showFeedback(GuessResult result);

    void showWin(String secret, int attempts);

    void showLoss(String secret);
}
