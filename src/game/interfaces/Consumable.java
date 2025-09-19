package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * An interface for items that can be consumed by an {@link Actor}.
 * Implementing classes define whether they can be consumed
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-08
 */
public interface Consumable {

    /**
     * Checks if this object can be consumed or not.
     *
     * @return true if the object is consumable, false otherwise
     */
    public boolean canBeConsumed();

    /**
     * Describe the behavior when this object is consumed by the given actor.
     *
     * @param actor the {@link Actor} consume the item
     * @return a message describe the result of the consumption
     */
    public String consumedBy(Actor actor);

    /**
     * Check the consumable will disappear or not after consuming in a specific time.
     *
     * @return true if disappear else false
     */
    public boolean isDisappear();
}
