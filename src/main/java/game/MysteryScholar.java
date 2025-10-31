package game;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.TriviaChallengeAction;
import game.api.APIManager;

/**
 * The {@code MysteryScholar} is a special non-player character (NPC) that
 * occasionally challenges the player with trivia questions fetched live
 * from the Open Trivia DB API through the {@link APIManager}.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-29
 */
public class MysteryScholar extends NonPlayerActor{
    /**
     * Shared {@link APIManager} instance used to fetch trivia questions.
     */
    private final APIManager apiManager;

    /**
     * Counts the number of turns since the scholar last acted.
     */
    private int turnCounter = 0;

    /**
     * The interval (in turns) between trivia challenges.
     */
    private static final int TURN = 5;

    /**
     * Constructs a new {@code MysteryScholar} with the given API manager.
     *
     * @param apiManager    the API manager responsible for retrieving trivia data
     */
    public MysteryScholar(APIManager apiManager) {
        super("Mystery Scholar", '¿', 100);
        this.apiManager = apiManager;
    }

    /**
     * Defines the actions that can be performed on this NPC by other actors.
     *
     * @param otherActor the Actor that might be performing attack
     * @param direction String representing the direction of the other Actor
     * @param map current GameMap
     *
     * @return  an {@link ActionList} containing the possible actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        turnCounter++;

        if (turnCounter % TURN == 0) {
            System.out.println("Calling...........");
            actions.add(new TriviaChallengeAction(apiManager));
        }
        return actions;
    }
}
