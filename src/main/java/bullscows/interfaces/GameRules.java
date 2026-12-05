package bullscows.interfaces;

import bullscows.model.GameState;
import bullscows.model.GuessResult;

/**
 * Правила гри. Нічого не вводить і не виводить.
 */
public interface GameRules {

    int getSecretLength();

    int getMaxAttempts();

    /** Припущення коректне, якщо це рівно getSecretLength() різних цифр. */
    boolean isValidGuess(String guess);

    /** Порівнює секретне число з припущенням і рахує бики та корів. */
    GuessResult evaluate(String secret, String guess);

    /** Перемога - коли всі цифри стоять на своїх місцях. */
    boolean isWin(GuessResult result);

    boolean hasAttemptsLeft(GameState state);
}
