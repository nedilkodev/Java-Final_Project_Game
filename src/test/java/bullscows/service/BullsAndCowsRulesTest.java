package bullscows.service;

import bullscows.model.GameState;
import bullscows.model.GuessResult;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BullsAndCowsRulesTest {

    private final BullsAndCowsRules rules = new BullsAndCowsRules();

    // Приклади з таблиці в README (розділ 1.3)
    @ParameterizedTest
    @CsvSource({
            "1234, 1243, 2, 2",
            "1234, 1567, 1, 0",
            "1234, 4321, 0, 4",
            "1234, 5678, 0, 0",
            "1234, 1234, 4, 0",
            "0123, 0132, 2, 2"
    })
    void evaluateCountsBullsAndCows(String secret, String guess, int bulls, int cows) {
        GuessResult result = rules.evaluate(secret, guess);

        assertEquals(bulls, result.bulls());
        assertEquals(cows, result.cows());
    }

    @ParameterizedTest
    @ValueSource(strings = {"1234", "0123", "9876"})
    void validGuessIsAccepted(String guess) {
        assertTrue(rules.isValidGuess(guess));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "123", "12345", "12a4", "1123", "12 4", "-123"})
    void invalidGuessIsRejected(String guess) {
        assertFalse(rules.isValidGuess(guess));
    }

    @Test
    void nullGuessIsRejected() {
        assertFalse(rules.isValidGuess(null));
    }

    @Test
    void fourBullsIsWin() {
        assertTrue(rules.isWin(new GuessResult(4, 0)));
    }

    @Test
    void threeBullsIsNotWin() {
        assertFalse(rules.isWin(new GuessResult(3, 1)));
    }

    @Test
    void attemptsRunOutAfterMaxAttempts() {
        GameState state = new GameState("1234");
        assertTrue(rules.hasAttemptsLeft(state));

        for (int i = 0; i < rules.getMaxAttempts(); i++) {
            state.registerAttempt();
        }

        assertFalse(rules.hasAttemptsLeft(state));
    }
}
