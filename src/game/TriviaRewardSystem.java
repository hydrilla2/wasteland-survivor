package game;

import edu.monash.fit2099.engine.actors.Actor;
import game.interfaces.PunishmentStrategy;
import game.interfaces.RewardStrategy;
import game.punishment.HealthLossPunishment;
import game.reward.HealReward;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TriviaRewardSystem {
    private final List<RewardStrategy> rewardOptions = new ArrayList<>();

    private final List<PunishmentStrategy> punishmentOptions =
            new ArrayList<>();

    public TriviaRewardSystem(){
        rewardOptions.add(new HealReward());
        punishmentOptions.add(new HealthLossPunishment());
    }
    public String applyResult(Actor player, boolean correct) {
        Scanner scanner = new Scanner(System.in);

        if (correct) {
            System.out.println("\nYou answered correctly! Choose your reward:");
            for (int i = 0; i < rewardOptions.size(); i++) {
                System.out.println((i + 1) + ". " + rewardOptions.get(i).getClass().getSimpleName());
            }

            int choice = getChoice(scanner, 1, rewardOptions.size());
            RewardStrategy chosen = rewardOptions.get(choice - 1);
            return chosen.applyEffect(player);

        } else {
            System.out.println("\nYou answered incorrectly. Choose your punishment:");
            for (int i = 0; i < punishmentOptions.size(); i++) {
                System.out.println((i + 1) + ". " + punishmentOptions.get(i).getClass().getSimpleName());
            }

            int choice = getChoice(scanner, 1, punishmentOptions.size());
            PunishmentStrategy chosen = punishmentOptions.get(choice - 1);
            return chosen.applyEffect(player);
        }
    }

    private int getChoice(Scanner scanner, int min, int max) {
        int choice;
        while (true) {
            System.out.print("Enter choice (" + min + "-" + max + "): ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                if (choice >= min && choice <= max)
                    return choice;
            }
            scanner.nextLine();
            System.out.println("Invalid choice.");
        }
    }
}
