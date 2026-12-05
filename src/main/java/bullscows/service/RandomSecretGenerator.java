package bullscows.service;

import bullscows.interfaces.SecretGenerator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Загадує випадкове число з різних цифр.
 */
public class RandomSecretGenerator implements SecretGenerator {

    private final Random random;

    public RandomSecretGenerator(Random random) {
        this.random = random;
    }

    @Override
    public String generate(int length) {
        if (length < 1 || length > 10) {
            throw new IllegalArgumentException("Довжина має бути від 1 до 10: " + length);
        }
        // Перемішуємо цифри 0-9 і беремо перші length - так вони точно різні
        List<Integer> digits = new ArrayList<>();
        for (int d = 0; d <= 9; d++) {
            digits.add(d);
        }
        Collections.shuffle(digits, random);

        StringBuilder secret = new StringBuilder();
        for (int i = 0; i < length; i++) {
            secret.append(digits.get(i));
        }
        return secret.toString();
    }
}
