package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.injector.ActionInjector;
import game.interfaces.Teleportable;

public class TeleportAction extends Action {
    private final Teleportable teleportable;
    private final int index;

    public TeleportAction(Teleportable teleportable,int order) {
        this.teleportable = teleportable;
        this.index = order;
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
        ActionInjector.getMoveActorAction(
                (teleportable.getTeleportLocations()).get(index),
                "by teleportation");
        return teleportable.teleportBy(actor);
    }

    /**
     * Returns a description of the action
     *
     * @param actor the actor performs the action
     * @return a string describing what location they can teleport to
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " teleports to " + teleportable.getTeleportLocations().get(index);
    }
}
