package bullscows;

import bullscows.interfaces.GameDisplay;
import bullscows.interfaces.GameRules;
import bullscows.interfaces.Player;
import bullscows.interfaces.SecretGenerator;
import bullscows.service.BullsAndCowsRules;
import bullscows.service.ConsoleGameDisplay;
import bullscows.service.HumanPlayer;
import bullscows.service.RandomSecretGenerator;

import java.util.Random;
import java.util.Scanner;

/**
 * Збирач програми: створює конкретні реалізації і передає їх у GameController.
 */
public class Main {

    public static void main(String[] args) {
        SecretGenerator generator = new RandomSecretGenerator(new Random());
        GameRules rules = new BullsAndCowsRules();
        Player player = new HumanPlayer(new Scanner(System.in));
        GameDisplay display = new ConsoleGameDisplay(System.out);

        GameController controller = new GameController(generator, rules, player, display);
        controller.play();
    }
}
