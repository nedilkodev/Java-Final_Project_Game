package bullscows.service;

import bullscows.interfaces.GameRules;
import bullscows.model.GameState;
import bullscows.model.GuessResult;

import java.util.HashSet;
import java.util.Set;

/**
 * Правила гри «Бики і корови»: 4 різні цифри, 10 спроб.
 */
public class BullsAndCowsRules implements GameRules {

    private static final int SECRET_LENGTH = 4;
    private static final int MAX_ATTEMPTS = 10;

    @Override
    public int getSecretLength() {
        return SECRET_LENGTH;
    }

    @Override
    public int getMaxAttempts() {
        return MAX_ATTEMPTS;
    }

    @Override
    public boolean isValidGuess(String guess) {
        if (guess == null || guess.length() != SECRET_LENGTH) {
            return false;
        }
        Set<Character> seen = new HashSet<>();
        for (char c : guess.toCharArray()) {
            boolean isDigit = c >= '0' && c <= '9';
            if (!isDigit || !seen.add(c)) { // не цифра або повтор
                return false;
            }
        }
        return true;
    }

    @Override
    public GuessResult evaluate(String secret, String guess) {
        int bulls = 0;
        int common = 0; // скільки цифр є в обох числах (на будь-якій позиції)
        for (int i = 0; i < SECRET_LENGTH; i++) {
            if (secret.charAt(i) == guess.charAt(i)) {
                bulls++;
            }
            if (secret.indexOf(guess.charAt(i)) >= 0) {
                common++;
            }
        }
        return new GuessResult(bulls, common - bulls);
    }

    @Override
    public boolean isWin(GuessResult result) {
        return result.bulls() == SECRET_LENGTH;
    }

    @Override
    public boolean hasAttemptsLeft(GameState state) {
        return state.getAttemptsUsed() < MAX_ATTEMPTS;
    }
}
