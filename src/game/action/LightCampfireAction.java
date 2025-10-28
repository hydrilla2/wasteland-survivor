package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.ground.Campfire;
import game.time.TimeManager;

/**
 * Action that places a Campfire at the player's current location.
 * Only available during daytime.
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-10-28
 */
public class LightCampfireAction extends Action {

    /**
     * Constructor.
     */
    public LightCampfireAction() {}

    /**
     * Places a campfire if conditions are met.
     *
     * @param actor the Actor lighting the campfire
     * @param map the map the actor is on
     * @return result message
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if (TimeManager.getInstance().isNight()) {
            return actor + " cannot light a campfire at night!";
        }

        map.locationOf(actor).setGround(new Campfire());
        return actor + " lights a campfire! It will provide warmth at night.";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " lights a campfire (provides +2 warmth to adjacent actors at night)";
    }
}