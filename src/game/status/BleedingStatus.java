package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A status effect that causes the affected Actor to bleed, taking damage each turn.
 * Default: 10 damage per turn for 2 turns. Also supports a parameterized constructor.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 1.0
 */
public class BleedingStatus implements Status {

    /** Damage dealt each tick. */
    private final int damagePerTick;

    /** Remaining ticks for the effect. */
    private int remainingTurns;

    /**
     * Construct a Bleeding status with custom values.
     *
     * @param damagePerTick damage to apply each tick
     * @param duration number of ticks the effect lasts
     */
    public BleedingStatus(int damagePerTick, int duration) {
        this.damagePerTick = damagePerTick;
        this.remainingTurns = duration;
    }

    /**
     * Construct a Bleeding status with default values (10 dmg/tick for 2 ticks).
     */
    public BleedingStatus() {
        this(10, 2);
    }

    /**
     * Applies damage to the affected actor for one tick and decrements remaining duration.
     * No effect if the status has already expired.
     *
     * @param gameEntity the affected entity (typically an {@link Actor})
     * @param location   the current location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (remainingTurns <= 0) {
            return;
        }
        // Avoid instanceof: try to treat the entity as an Actor via capability
        Actor actor = gameEntity.asCapability(Actor.class).orElse(null);
        if (actor != null) {
            actor.hurt(damagePerTick);
            // Print the damage message like burning does
            System.out.println(actor + " takes " + damagePerTick + " bleed damage!");
        }
        remainingTurns--;
    }

    /**
     * Indicates whether the bleeding effect is still active.
     *
     * @return true if remaining duration is greater than zero; false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return remainingTurns > 0;
    }

    /**
     * Returns a human-readable summary of the bleeding effect and remaining duration.
     *
     * @return a string representation useful for UI and debugging
     */
    @Override
    public String toString() {
        return "Bleeding (" + remainingTurns + " turns remaining)";
    }
}