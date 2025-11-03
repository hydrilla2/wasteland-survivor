package game.plant;

/**
 * Defines the different actions or abilities that a plant can perform.
 * Each ability can be configured with its own interval and probability.
 *
 * @author TAN YING BIN
 */
public enum PlantAbility {
    /** Allows a plant to grow into its next stage. */
    CAN_GROW,

    /** Allows a plant to produce fruit periodically. */
    CAN_PRODUCE_FRUIT,

    /** Allows a plant to reproduce by dropping seeds nearby. */
    CAN_PRODUCE_SEED,

    /** Allows a plant to produce fruit when an actor is nearby*/
    CAN_PRODUCE_FRUIT_SURROUNDED
}
