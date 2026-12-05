package bullscows;

import bullscows.interfaces.GameDisplay;
import bullscows.interfaces.Player;
import bullscows.interfaces.SecretGenerator;
import bullscows.model.GuessResult;
import bullscows.service.BullsAndCowsRules;
import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Перевіряє GameController без консолі і без Scanner:
 * замість справжніх Player, SecretGenerator і GameDisplay підставляємо прості заглушки.
 */
class GameControllerTest {

    /** Гравець зі сценарієм: віддає заздалегідь задані припущення. */
    private static class ScriptedPlayer implements Player {
        private final Deque<String> guesses;

        ScriptedPlayer(String... guesses) {
            this.guesses = new ArrayDeque<>(List.of(guesses));
        }

        @Override
        public String getGuess() {
            if (guesses.isEmpty()) {
                throw new IllegalStateException("Сценарій гравця закінчився");
            }
            return guesses.poll();
        }
    }

    /** Генератор, який завжди загадує одне й те саме число. */
    private static class FixedSecretGenerator implements SecretGenerator {
        private final String secret;

        FixedSecretGenerator(String secret) {
            this.secret = secret;
        }

        @Override
        public String generate(int length) {
            return secret;
        }
    }

    /** Дисплей, який нічого не друкує, а лише запам'ятовує, що його просили показати. */
    private static class RecordingDisplay implements GameDisplay {
        final List<String> events = new ArrayList<>();

        @Override
        public void showWelcome(int secretLength, int maxAttempts) {
            events.add("welcome");
        }

        @Override
        public void showAttemptPrompt(int attempt, int maxAttempts) {
            events.add("prompt:" + attempt);
        }

        @Override
        public void showInvalidGuess(int secretLength) {
            events.add("invalid");
        }

        @Override
        public void showFeedback(GuessResult result) {
            events.add("feedback:" + result.bulls() + "/" + result.cows());
        }

        @Override
        public void showWin(String secret, int attempts) {
            events.add("win:" + secret + ":" + attempts);
        }

        @Override
        public void showLoss(String secret) {
            events.add("loss:" + secret);
        }
    }

    /** Запускає одну гру з заданим секретом і сценарієм гравця. */
    private RecordingDisplay play(String secret, String... guesses) {
        RecordingDisplay display = new RecordingDisplay();
        GameController controller = new GameController(
                new FixedSecretGenerator(secret),
                new BullsAndCowsRules(),
                new ScriptedPlayer(guesses),
                display);
        controller.play();
        return display;
    }

    @Test
    void playerWinsOnSecondAttempt() {
        RecordingDisplay display = play("4271", "1234", "4271");

        assertEquals(
                List.of("welcome", "prompt:1", "feedback:1/2", "prompt:2", "feedback:4/0", "win:4271:2"),
                display.events);
    }

    @Test
    void playerLosesAfterTenWrongAttempts() {
        String[] wrongGuesses = new String[10];
        Arrays.fill(wrongGuesses, "5678");

        RecordingDisplay display = play("1234", wrongGuesses);

        assertEquals("loss:1234", display.events.get(display.events.size() - 1));
        assertEquals(10, Collections.frequency(display.events, "feedback:0/0"));
    }

    @Test
    void invalidGuessDoesNotUseAttempt() {
        RecordingDisplay display = play("4271", "12", "1123", "abcd", "4271");

        assertEquals(3, Collections.frequency(display.events, "invalid"));
        // Усі три помилки були до першої коректної спроби, тому перемога - з 1-ї спроби
        assertEquals("win:4271:1", display.events.get(display.events.size() - 1));
    }
}
