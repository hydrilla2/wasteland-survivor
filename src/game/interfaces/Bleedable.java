package game.interfaces;

/**
 * Represents any entity capable of receiving bleeding damage.
 *
 * @author NG MING JUN
 * @version 1.0
 * @since 2025-10-3
 */

public interface Bleedable {

    /**
     * Inflicts a specified amount of bleeding damage to the implementing entity.
     * <p>
     * This method is typically called each turn while the entity is under
     * a {@link game.status.BleedingStatus} effect.
     * Implementations may reduce health points, trigger visual effects,
     * or apply additional logic depending on the game design.
     * </p>
     *
     * @param damage the amount of damage dealt by the bleeding effect
     */
    public void bleed(int damage);
}
