package game.api;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import game.interfaces.PunishmentStrategy;
import game.interfaces.RewardStrategy;
import game.punishment.HealthLossPunishment;
import game.reward.HealReward;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * This class manages the outcomes of the trivia challenge initiated by the
 * {@link game.MysteryScholar}.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-29
 */
public class TriviaRewardSystem {
    /**
     * Available reward strategies that can be applied for correct answers.
     */
    private final List<RewardStrategy> rewardOptions = new ArrayList<>();

    /**
     * Available punishment strategies that can be applied for incorrect answers.
     */
    private final List<PunishmentStrategy> punishmentOptions =
            new ArrayList<>();

    /**
     * Shared display for in-game text interactions.
     */
    private final Display display = new Display();

    /**
     * Constructs a new {@code TriviaRewardSystem} with default reward and punishment types.
     */
    public TriviaRewardSystem(){
        rewardOptions.add(new HealReward());
        punishmentOptions.add(new HealthLossPunishment());
    }

    /**
     * Applies the result of a trivia challenge to the given player.
     *
     * @param player    the {@link Actor} (usually the player) affected by the outcome
     * @param correct   {@code true} if the answer was correct; {@code false} otherwise
     * @return  a string describing the effect that was applied to the player
     */
    public String applyResult(Actor player, boolean correct,
                              String correctAnswer) {
        Scanner scanner = new Scanner(System.in);

        if (correct) {
            display.println("\nYou answered correctly! Choose your reward:");
            for (int i = 0; i < rewardOptions.size(); i++) {
                display.println((i + 1) + ". " + rewardOptions.get(i).getClass().getSimpleName());
            }

            int choice = getChoice(scanner, 1, rewardOptions.size());
            RewardStrategy chosen = rewardOptions.get(choice - 1);
            return chosen.applyEffect(player);

        } else {
            display.println("\nThe correct answer is " + correctAnswer);
            display.println("You answered incorrectly. Choose your punishment:");
            for (int i = 0; i < punishmentOptions.size(); i++) {
                display.println((i + 1) + ". " + punishmentOptions.get(i).getClass().getSimpleName());
            }

            int choice = getChoice(scanner, 1, punishmentOptions.size());
            PunishmentStrategy chosen = punishmentOptions.get(choice - 1);
            return chosen.applyEffect(player);
        }
    }

    /**
     * Prompts the player to select an option and validates the input range.
     *
     * @param scanner   the {@link Scanner} object used for reading user input
     * @param min   the minimum valid option number
     * @param max   the maximum valid option number
     * @return  the validated option number chosen by the player
     */
    private int getChoice(Scanner scanner, int min, int max) {
        int choice;
        while (true) {
            display.print("Enter choice (" + min + "-" + max + "): ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                if (choice >= min && choice <= max)
                    return choice;
            }
            scanner.nextLine();
            display.println("Invalid choice.");
        }
    }
}
