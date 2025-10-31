package game.ability;

/**
 * Use this enum to represent abilities.
 * Example #1: if the player can jump over walls, you can attach Abilities.WALL_JUMP to the Player class
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public enum Abilities {
    /**
     * The actor can attack other actors
     */
    CAN_ATTACK,
    /**
     * The actor can be attacked by other actors
     */
    CAN_BE_ATTACKED,
    /**
     * The actor can tame animal
     */
    CAN_TAME,
    /**
     * The actor can spawn other creatures
     */
    CAN_SPAWN,
    /**
     * The actor is resistant to cold environments or attacks
     */
    COLD_RESISTANT,
    /**
     * The actor can consume items
     */
    CONSUMER,
    /**
     * The actor can ignite surrounding
     */
    CAN_IGNITE_SURROUNDING,
    /**
     * The actor can make target burn
     */
    CAN_BURN_TARGET,
    /**
     * The actor can make target frostbitten
     */
    CAN_FROSTBITE_TARGET
}
