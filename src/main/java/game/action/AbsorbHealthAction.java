package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An action that allows an actor to absorb health from a target actor.
 * The actor heals by the amount of health absorbed.
 *
 * @author Tan YING BIN
 * @version 1.0
 * @since 2025-10-8
 */
public class AbsorbHealthAction extends Action {

    /** The target actor whose health will be absorbed. */
    private final Actor target;

    /** The direction of the target relative to the performer. */
    private String direction;

    /** The amount of health to drain from the target. */
    private int absorbHealthPoint;

    /**
     * Creates an AbsorbHealthAction.
     *
     * @param target the actor to absorb health from
     * @param absorbHealthPoint the amount of health to absorb
     * @param direction the direction of the target relative to the actor
     */
    public AbsorbHealthAction(Actor target, int absorbHealthPoint, String direction) {
        this.target = target;
        this.absorbHealthPoint = absorbHealthPoint;
        this.direction = direction;
    }

    /**
     * Executes the action by damaging the target and healing the actor.
     * If the target becomes unconscious, triggers the unconscious method.
     *
     * @param actor the actor performing the action
     * @param map the game map
     * @return description of the action outcome
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        target.hurt(absorbHealthPoint);
        actor.heal(absorbHealthPoint);
        String result = menuDescription(actor);
        if (!target.isConscious()) {
            result += "\n" + target.unconscious(actor, map);
        }

        return result;
    }

    /**
     * Returns a description of this action for display on menu.
     *
     * @param actor the actor performs this action
     * @return a string describes the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " absorbs the health from " + target + " at " + direction + " by " + absorbHealthPoint;
    }
}
