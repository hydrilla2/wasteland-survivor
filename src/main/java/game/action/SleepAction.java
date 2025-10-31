package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import game.interfaces.Sleepable;
import game.time.TimeManager;
import game.attribute.Attribute;

/**
 * An action handles the sleeping process of the actor
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-08
 */
public class SleepAction extends Action {

    /** The {@link Sleepable} object relates to this action. */
    private final Sleepable sleepable;

    /** Flag to track if this is the first execution of sleep */
    private boolean isFirstExecution = true;

    /**
     * Creates a new {@link SleepAction} for the given {@link Sleepable} object.
     *
     * @param sleepable the object providing sleep function
     */
    public SleepAction(Sleepable sleepable){
        this.sleepable = sleepable;
    }

    /**
     * Allow the actor to sleep.
     *
     * @param actor the actor performs the sleep action
     * @param map   the map contains the actor
     * @return a String describes the outcome of the action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if (!TimeManager.getInstance().isNight()) {
            return actor + " can only sleep at night!";
        }

        String result = sleepable.sleepBy(actor);

        // If sleep just finished (sleepTime is now 0), apply the restoration
        if (sleepable.getSleepTime() == 0 && !isFirstExecution) {
            actor.heal(50);
            actor.modifyAttribute(Attribute.HYDRATION, ActorAttributeOperation.INCREASE, 10);
            actor.modifyAttribute(Attribute.WARMTH, ActorAttributeOperation.INCREASE, 10);
            result += "\n" + actor + " wakes up refreshed! (+50 HP, +10 Hydration, +10 Warmth)";
            isFirstExecution = true; // Reset for next sleep
        } else {
            isFirstExecution = false;
        }

        return result;
    }

    /**
     * Returns a description of sleep turn to display in the menu.
     *
     * @param actor The actor performing the action.
     * @return a String that how many turns will be slept
     */
    @Override
    public String menuDescription(Actor actor) {
        return "Sleep " + sleepable.getSleepTime() + " turns";
    }

    /**
     * Determines the next action in a multiple turn.
     * Regenerate the sleep when time ends
     *
     * @return the next {@link Action} if sleeping continues, or {@link null} when finish sleeping
     */
    @Override
    public Action getNextAction() {
        if (sleepable.getSleepTime() > 0){
            return this;
        }
        sleepable.generateSleepTime();

        return null;
    }
}