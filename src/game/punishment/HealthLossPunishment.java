package game.punishment;

import edu.monash.fit2099.engine.actors.Actor;
import game.interfaces.PunishmentStrategy;

/**
 * A concrete implementation of {@link PunishmentStrategy} that reduces a
 * fixed amount of health points (HP) from the target {@link Actor}.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-29
 */
public class HealthLossPunishment implements PunishmentStrategy {
    /**
     * The amount of HP deducted from the actor.
     */
    private final int HEALTH_LOSS = 5;

    /**
     * Applies a health loss effect to the target {@link Actor}.
     *
     * @param player the target actor that the effect is applied to
     * @return  a descriptive message of the applied punishment effect
     */
    @Override
    public String applyEffect(Actor player) {
        player.hurt(HEALTH_LOSS);
        return player + " decrease HP by " + HEALTH_LOSS;
    }
}
