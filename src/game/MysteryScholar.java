package game;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.TriviaChallengeAction;
import game.api.APIManager;

public class MysteryScholar extends NonPlayerActor{
    private final APIManager apiManager;

    private int turnCounter = 0;

    private static final int TURN = 5;

    public MysteryScholar(APIManager apiManager) {
        super("Mystery Scholar", '¿', 100);
        this.apiManager = apiManager;
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        turnCounter++;

        if (turnCounter % TURN == 0) {
            System.out.println("Calling...........");
            actions.add(new TriviaChallengeAction(this, apiManager));
        }
        return actions;
    }
}
