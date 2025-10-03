package game.status;

/**
 * Represents different status effects for actors.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public enum Status {
    /**
     * The status that hostile the player
     */
    HOSTILE_TO_PLAYER,
    /**
     * The status that can create a new type of ground
     */
    CREATE_GROUND,
    /**
     * The status that can absorb the health from others
     */
    ABSORB_HEALTH,
}
