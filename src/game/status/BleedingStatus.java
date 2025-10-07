package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.interfaces.Bleedable;

/**
 * A status effect that causes the affected object to bleed, taking damage each turn.
 *
 * @author Tan Ying Bin
 * @version 2.0
 * @since 2025-09-10
 */
public class BleedingStatus implements Status {

    private final int damagePerTick;
    private int remainingTurns;
    private final Bleedable bleedable;

    public BleedingStatus(Bleedable bleedable, int damagePerTick, int duration) {
        this.bleedable = bleedable;
        this.damagePerTick = damagePerTick;
        this.remainingTurns = duration;
    }

    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (remainingTurns <= 0) {
            return;
        }

        if (bleedable != null) {
            bleedable.bleed(damagePerTick);
            remainingTurns--;
            System.out.println(this);
        }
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