package bullscows.service;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RandomSecretGeneratorTest {

    // Random із фіксованим seed - тест завжди відтворюється однаково
    private final RandomSecretGenerator generator = new RandomSecretGenerator(new Random(42));

    @Test
    void generatesFourDifferentDigits() {
        for (int i = 0; i < 100; i++) {
            String secret = generator.generate(4);

            assertEquals(4, secret.length());
            assertTrue(secret.chars().allMatch(c -> c >= '0' && c <= '9'));
            assertEquals(4, secret.chars().distinct().count());
        }
    }

    @Test
    void tooLongSecretIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> generator.generate(11));
    }
}
