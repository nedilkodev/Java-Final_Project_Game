package bullscows.interfaces;

/**
 * Гравець: джерело припущень.
 */
public interface Player {

    /** Повертає чергове припущення «як є» (перевірка коректності - справа GameRules). */
    String getGuess();
}
