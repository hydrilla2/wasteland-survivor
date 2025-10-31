package game.reward;

import edu.monash.fit2099.engine.actors.Actor;
import game.interfaces.RewardStrategy;

/**
 * A concrete implementation of {@link RewardStrategy} that restores a fixed
 * amount of health points (HP) to the target {@link Actor}.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-29
 */
public class HealReward implements RewardStrategy {
    /**
     * The amount of HP restored to the actor.
     */
    private final int HEALING_POINT = 10;

    /**
     * Heals the target {@link Actor} by a fixed amount of HP.
     *
     * @param player the target actor that the effect is applied to
     * @return  a descriptive message of the applied healing effect
     */
    @Override
    public String applyEffect(Actor player) {
        player.heal(HEALING_POINT);
        return player + " get healed by " + HEALING_POINT + " " +
                "HP";
    }
}
