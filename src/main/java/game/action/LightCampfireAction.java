package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.ground.Campfire;

/**
 * Action that allows an actor to light a campfire at their current location.
 * Campfires can only be lit during daytime hours.
 * Once lit, the campfire will provide warmth to nearby actors during nighttime
 * and will burn for 5 turns before turning into ash.
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-10-28
 */
public class LightCampfireAction extends Action {

    /**
     * Executes the action of lighting a campfire.
     * Checks if it is currently daytime before allowing the campfire to be lit.
     * If successful, places a new Campfire at the actor's current location.
     *
     * @param actor the Actor performing this action
     * @param map the GameMap containing the actor
     * @return a description of what happened as a result of this action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        Location location = map.locationOf(actor);

        // Check if it's daytime
        if (game.time.TimeManager.getInstance().isNight()) {
            return actor + " can only light campfires during the day!";
        }

        // Prevent lighting multiple campfires in the same spot
        if (location.getGround() instanceof Campfire) {
            return "A campfire is already burning here!";
        }

        // Place campfire at current location
        location.setGround(new Campfire());

        return actor + " lights a campfire!";
    }

    /**
     * Returns a description of this action suitable for displaying in a menu.
     *
     * @param actor the Actor performing this action
     * @return a string describing the action for menu display
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " lights a campfire";
    }
}
