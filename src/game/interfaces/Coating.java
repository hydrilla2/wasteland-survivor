package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.ability.ItemAbility;

/**
 * Represents an item that can act as a coating, applying a special ability
 * to an {@link Actor} or another item when used.
 *
 * @author Hng Wei En, NG MING JUN
 * @version 1.0
 * @since 2025-10-1
 */
public interface Coating {

    /**
     * Gets the ability associated with this coating.
     *
     * @return the {@link ItemAbility} granted by this coating
     */
    public ItemAbility getAbility();

    /**
     * Defines what happens when this coating is applied to the given actor.
     *
     * @param actor the {@link Actor} that receives the coating
     */
    public void coated(Actor actor);

    /**
     * Applies the effect of this coating on a target actor within the game map.
     *
     * @param target the {@link Actor} affected by the coating's effect
     * @param map the current {@link GameMap} context
     */
    public void applyEffect(Actor target, GameMap map);
}
