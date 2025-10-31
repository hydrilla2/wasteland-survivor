package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.MysteryScholar;
import game.TriviaRewardSystem;
import game.api.APIManager;
import game.api.TriviaQuestion;

import java.util.List;
import java.util.Scanner;

public class TriviaChallengeAction extends Action {
    private final MysteryScholar scholar;

    private final APIManager apiManager;

    public TriviaChallengeAction (MysteryScholar scholar,
                                  APIManager apiManager) {
        this.scholar = scholar;
        this.apiManager = apiManager;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        apiManager.update("trivia");

        TriviaQuestion question = apiManager.getData("trivia",
                TriviaQuestion.class);

        if (question == null) {
            return "The Scholar seems lost in thought. Try again later.";
        }

        System.out.println("\nThe Scholar asks: " + question.getQuestion());
        List<String> options = question.getOptions();
        for (int i = 0; i < options.size(); i++)
            System.out.println((i + 1) + ". " + options.get(i));

        System.out.print("Choose (1-" + options.size() + "): ");
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();

        String answer = options.get(choice - 1);
        boolean correct = answer.equals(question.getCorrectAnswer());

        TriviaRewardSystem system = new TriviaRewardSystem();
        String result = system.applyResult(actor, correct);
        return result;
    }

    @Override
    public String menuDescription (Actor actor) {
        return "Talk to the Mystery Scholar";
    }
}
