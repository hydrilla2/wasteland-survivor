package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * An action that allows an actor to change the ground at their current location
 * to a new ground type.
 */
public class CreateGroundAction extends Action {

    private Ground originalGround;
    private Ground newGround;
    private String action;

    /**
     * Creates a CreateGroundAction.
     *
     * @param originalGround the current ground at the location
     * @param newGround the ground to replace it with
     * @param action description of the action
     */
    public CreateGroundAction(Ground originalGround,Ground newGround,String action) {
        this.originalGround = originalGround;
        this.newGround = newGround;
        this.action = action;
    }

    /**
     * Executes the action by replacing the ground at the actor's location.
     *
     * @param actor the actor performing the action
     * @param map the game map
     * @return description of the action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        map.locationOf(actor).setGround(newGround);
        return menuDescription(actor);
    }

    /**
     * Returns a description of this action for menus.
     *
     * @param actor the actor performs the action
     * @return a string describes the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " " + action + " " + originalGround + " to " + newGround;
    }
}
