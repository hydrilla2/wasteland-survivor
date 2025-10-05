package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A status effect that causes the affected Actor to bleed, taking damage each turn.
 * <p>
 * Default Values:
 * <ul>
 *   <li>Damage per turn: 10</li>
 *   <li>Duration: 2 turns</li>
 * </ul>
 * This effect stacks - multiple bleeding effects can be active simultaneously,
 * each dealing their damage independently.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class BleedingStatus implements Status {

    /** Damage dealt each tick */
    private final int damagePerTick;

    /** Remaining ticks for the effect */
    private int remainingTurns;

    /**
     * Construct a Bleeding status with custom damage and duration values.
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
     * Applies bleed damage to the affected actor for one tick and decrements remaining duration.
     * Uses the entity's Actor capability to apply damage without instanceof checks.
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

        // Use capability instead of instanceof
        Actor actor = gameEntity.asCapability(Actor.class).orElse(null);
        if (actor != null) {
            actor.hurt(damagePerTick);
            System.out.println(actor + " takes " + damagePerTick + " bleed damage!");
        }

        remainingTurns--;
        System.out.println(this);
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