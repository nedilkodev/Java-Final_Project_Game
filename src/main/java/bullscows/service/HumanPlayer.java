package bullscows.service;

import bullscows.interfaces.Player;

import java.util.Scanner;

/**
 * Гравець-людина: читає припущення з консолі.
 */
public class HumanPlayer implements Player {

    private final Scanner scanner;

    public HumanPlayer(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public String getGuess() {
        return scanner.nextLine();
    }
}
