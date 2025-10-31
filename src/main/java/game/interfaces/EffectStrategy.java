package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * This class defines a unified contract for applying gameplay effects
 * (either beneficial or harmful) to an {@link Actor}.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-29
 */
public interface EffectStrategy {
    /**
     * Applies the defined effect to the given {@link Actor}.
     *
     * @param actor the target actor that the effect is applied to
     * @return  a descriptive message of the applied effect for display
     */
    public String applyEffect(Actor actor);
}
