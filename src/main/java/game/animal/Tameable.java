package game.animal;

import edu.monash.fit2099.engine.actors.Actor;


/**
 * Represent the behaviour that can be done for the tameable
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */

public interface Tameable {
    /**
     * Apply the taming effect. Set the animal to "tamed" and set its owner if successful.
     *
     * @param tamer the actor that tries to tame the animal
     */
    public String tameBy(Actor tamer);

    /**
     * Whether this tameable is currently tamed.
     */
    public boolean isTamed();

    /**
     * Check if the actor is the owner or not
     *
     * @param actor the actor is the owner of tameable or not
     * @return true if is the owner of tameable, else false
     */
    public boolean isOwner(Actor actor);
}
