package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;


/**
 * An interface for items that can be slept by an {@link Actor}.
 *
 * Implementing classes are expected to manage sleep duration and provide
 * custom behavior when an actor sleeps.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-08
 */
public interface Sleepable {

    /**
     * Describe the sleep behavior for the actor.
     *
     * @param actor the {@link Actor} can sleep
     * @return a message describe the outcome of the sleep action
     */
    public String sleepBy(Actor actor);

    /**
     * Generates the duration of sleep time.
     *
     */
    public void generateSleepTime();

    /**
     * Gets the sleep time.
     *
     * @return the duration of sleep time in turns
     */
    public int getSleepTime();
}
