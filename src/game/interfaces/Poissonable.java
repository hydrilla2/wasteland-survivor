package game.interfaces;

/**
 * Represents an entity that can be affected by poison damage.
 * <p>
 * Classes implementing {@code Poissonable} define how they respond when
 * poisoned. Typically, this means reducing health or applying other
 * detrimental effects each turn while the poison is active.
 * </p>
 *
 * @author NG MING JUN
 * @version 1.0
 * @since 2025-09-30
 */
public interface Poissonable {

    /**
     * Applies poison damage to this entity.
     *
     * @param damage the amount of poison damage dealt
     */
    public void poissonate(int damage);
}
