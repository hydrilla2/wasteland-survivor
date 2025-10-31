package game.item;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.injector.ActionInjector;
import game.interfaces.Sleepable;
import game.time.TimeManager;

/**
 * A class that implemented Sleepable that can be slept by an actor to have a rest.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-08
 */
public class Bedroll extends Item implements Sleepable {

    /** The sleeping duration. */
    private int sleepTime;

    /**
     * Constructor
     *
     * Creates a new Bedroll class and generate the sleepTime
     */
    public Bedroll() {
        super("Bedroll", '=', true);
        this.generateSleepTime();
    }

    /**
     * Provides actions available to actor at that location.
     *
     * @param location the location that the bedroll at
     * @return an {@link ActionList} contains sleep actions
     */
    @Override
    public ActionList allowableActions(Location location) {
        ActionList actions = new ActionList();

        // Only add SleepAction if it is currently night
        if (TimeManager.getInstance().isNight()) {
            actions.add(ActionInjector.getSleepAction(this));
        }

        return actions;
    }

    /**
     * Describe the sleep behavior for the actor.
     *
     * It will deduct one for the sleepTime in each turn
     *
     * @param actor the actor can sleep on the item
     * @return a message describes the remaining sleep turn
     */
    @Override
    public String sleepBy(Actor actor) {
        sleepTime --;
        return actor + " sleep for " + sleepTime + " turns";
    }

    /**
     * Generates the duration of sleep time.
     * Fixed at 3 turns as per REQ4 specification.
     */
    public void generateSleepTime(){
        this.sleepTime = 3;  // Fixed 3 turns for REQ4
    }

    /**
     * Getting the sleepTime
     *
     * @return the sleepTime
     */
    public int getSleepTime(){
        return this.sleepTime;
    }
}
