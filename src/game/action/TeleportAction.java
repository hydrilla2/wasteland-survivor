package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.injector.ActionInjector;
import game.interfaces.Teleportable;


/**
 * An action that tries to teleport an actor to a location
 *
 * @author Tan Le Han
 * Modified by:
 * Tan Ying Bin
 */
public class TeleportAction extends Action {
    private final Teleportable teleportable;
    private final Location location;

    public TeleportAction(Teleportable teleportable,Location location) {
        this.teleportable = teleportable;
        this.location = location;
    }

    /**
     * Executes the teleport action.
     *
     *
     * @param actor the actor performs the action
     * @param map the game map contains the actor.
     * @return a string describes the teleportation outcome
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        System.out.println(ActionInjector.getMoveActorAction(
                location, "by teleportation").
                execute(actor,location.map()));
        return teleportable.teleportBy(actor, location);
    }

    /**
     * Returns a description of the action
     *
     * @param actor the actor performs the action
     * @return a string describing what location they can teleport to
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " teleports to " + location;
    }
}
