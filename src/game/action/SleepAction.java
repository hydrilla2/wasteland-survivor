package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.interfaces.Sleepable;
import game.time.TimeManager;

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
        return sleepable.sleepBy(actor);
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
     * Regenerate the sleep time when ends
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