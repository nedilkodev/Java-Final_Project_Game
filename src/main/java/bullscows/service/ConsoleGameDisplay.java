package bullscows.service;

import bullscows.interfaces.GameDisplay;
import bullscows.model.GuessResult;

import java.io.PrintStream;

/**
 * Виводить повідомлення гри в консоль.
 */
public class ConsoleGameDisplay implements GameDisplay {

    private final PrintStream out;

    public ConsoleGameDisplay(PrintStream out) {
        this.out = out;
    }

    @Override
    public void showWelcome(int secretLength, int maxAttempts) {
        out.println("=== Бики і корови ===");
        out.println("Я загадав " + secretLength + "-значне число з різних цифр. У вас "
                + maxAttempts + " спроб.");
        out.println();
    }

    @Override
    public void showAttemptPrompt(int attempt, int maxAttempts) {
        out.print("Спроба " + attempt + "/" + maxAttempts + ". Ваше припущення: ");
        out.flush();
    }

    @Override
    public void showInvalidGuess(int secretLength) {
        out.println("Помилка: введіть рівно " + secretLength + " різні цифри.");
        out.println();
    }

    @Override
    public void showFeedback(GuessResult result) {
        out.println("Бики: " + result.bulls() + ", Корови: " + result.cows());
        out.println();
    }

    @Override
    public void showWin(String secret, int attempts) {
        out.println("Вітаю! Ви вгадали число " + secret + " за " + attempts + " спроби.");
    }

    @Override
    public void showLoss(String secret) {
        out.println("Спроби закінчились. Загадане число: " + secret + ".");
    }
}
