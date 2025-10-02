package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A status effect that causes the affected Actor to bleed, taking damage each turn.
 * Default: 10 damage per turn for 2 turns. Also supports a parameterized constructor.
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

    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (remainingTurns <= 0) {
            return;
        }
        if (gameEntity instanceof Actor) {
            ((Actor) gameEntity).hurt(damagePerTick);
        }
        remainingTurns--;
        System.out.println(this);
    }

    @Override
    public boolean isStatusActive() {
        return remainingTurns > 0;
    }

    @Override
    public String toString() {
        return "Bleeding (" + remainingTurns + " turns remaining)";
    }
}