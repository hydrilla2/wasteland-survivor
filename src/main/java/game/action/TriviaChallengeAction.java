package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.api.TriviaRewardSystem;
import game.api.APIManager;
import game.api.TriviaQuestion;

import java.util.List;
import java.util.Scanner;

/**
 * This class represents an interactive dialogue between the player and the
 * {@code MysteryScholar}, where the player must answer
 * a trivia question fetched live from the Open Trivia DB API.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-29
 */
public class TriviaChallengeAction extends Action {
    /**
     *  Manager responsible for retrieving trivia questions from the API.
     */
    private final APIManager apiManager;

    /**
     * Display for user interaction.
     */
    private final Display display = new Display();

    /**
     * Constructs a new {@code TriviaChallengeAction} that retrieves trivia questions
     * via the specified {@link APIManager}.
     *
     * @param apiManager    the API manager responsible for providing trivia data
     */
    public TriviaChallengeAction (APIManager apiManager) {
        this.apiManager = apiManager;
    }

    /**
     * Executes the trivia challenge.
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return  a string describing the result of the trivia challenge
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        apiManager.update("trivia");

        TriviaQuestion question = apiManager.getData("trivia");

        if (question == null) {
            return "The Scholar seems lost in thought. Try again later.";
        }

        display.println("\nThe Scholar asks: " + question.getQuestion());
        List<String> options = question.getOptions();
        for (int i = 0; i < options.size(); i++)
            display.println((i + 1) + ". " + options.get(i));

        display.print("Choose (1-" + options.size() + "): ");
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();

        String answer = options.get(choice - 1);
        String correctAnswer = question.getCorrectAnswer();
        boolean correct = answer.equals(correctAnswer);

        TriviaRewardSystem system = new TriviaRewardSystem();
        return system.applyResult(actor, correct, correctAnswer);
    }

    /**
     * Returns a short description for the in-game action menu.
     *
     * @param actor The actor performing the action.
     * @return  the menu description for this action
     */
    @Override
    public String menuDescription (Actor actor) {
        return actor + " talk to the Mystery Scholar";
    }
}
