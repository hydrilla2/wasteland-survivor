package game.interfaces;

import game.ability.ItemAbility;

/**
 * Represents an entity that can be coated with a {@link Coating}.
 * <p>
 * Classes implementing {@code Coatable} can have coatings applied to them,
 * which in turn provide additional {@link ItemAbility abilities}.
 * Implementations are responsible for managing the current coating and
 * enabling/disabling its effects appropriately.
 * </p>
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-1
 */
public interface Coatable {

    /**
     * Adds the given ability to this coatable entity.
     *
     * @param ability the {@link ItemAbility} to add
     */
    public void addAbility(ItemAbility ability);

    /**
     * Removes the given ability from this coatable entity.
     */
    public void removeAbility();

    /**
     * Check if there is coating applied to the weapon.
     *
     * @return true if there is coating applied to the weapon,
     *          false otherwise
     */
    public boolean hasCoating();

    /**
     * Sets or replaces the current coating on this entity.
     *
     * @param coating the {@link Coating} to apply, or {@code null} to clear
     */
    public void setCurrentCoating(Coating coating);

    /**
     * Check if the weapon is currently coated with the same Coating source
     *
     * @param coating the current {@link Coating}
     * @return  true if the weapon is currently coated with the same Coating
     *          source,
     *          false otherwise
     */
    public boolean isCoatingSame(Coating coating);

}
