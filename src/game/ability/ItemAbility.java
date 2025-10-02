package game.ability;

/**
 * Represents the different abilities that an item can provide
 * to an actor.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-08
 */
public enum ItemAbility {
    /**
     * The item that can be eaten by the actor such as fruit
     */
    CAN_BE_EATEN,

    /**
     * Represents a poisonous effect, dealing damage
     * over time to the affected actor.
     */
    POISON,

    /**
     * Represents a frostbite effect, reducing warmth
     * or applying cold-related damage over time.
     */
    FROSTBITE
}
