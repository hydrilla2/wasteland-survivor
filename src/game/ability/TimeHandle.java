package game.ability;

/**
 * Represents the timing behavior for state deactivation.
 *
 * This enum helps control when a state becomes inactive,
 * allowing for a delayed transitions.
 *
 */
public enum TimeHandle {
    /**
     *  No delay is currently applied. *
     */
    ORIGINAL_NON_DELAY,

    /**
     * Shows the deactivation should be delayed by one turn.
     */
    DELAY,

    /**
     * Shows deactivation should occur immediately with no delay.
     */
    NON_DELAY
}
