package game.interfaces;

/**
 * Represents an entity that can be affected by frostbite damage.
 * <p>
 * Classes implementing {@code Frostable} define how they respond when
 * exposed to freezing or frostbite effects. Typically, this means
 * reducing health, movement speed, or applying other penalties caused
 * by cold damage over time.
 * </p>
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-1
 */
public interface Frostable {

    /**
     * Applies frostbite damage to this entity.
     *
     * @param damage the amount of frostbite damage dealt
     */
    public void frostbitten(int damage);
}
