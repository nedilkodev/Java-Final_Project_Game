package bullscows.interfaces;

/**
 * Загадує секретне число.
 */
public interface SecretGenerator {

    /** Повертає секретне число заданої довжини з різних цифр. */
    String generate(int length);
}
