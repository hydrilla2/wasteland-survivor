package game.interfaces;

/**
 * Represents an object that can bleed and take bleeding damage over time.
 *
 * This interface follows the same pattern as Flammable, allowing objects
 * to handle bleeding damage in their own way.
 *
 * @author Farida
 * @version 1.0
 * @since 2025-10-06
 */
public interface Bleedable {

    /**
     * Applies bleed damage to this object.
     *
     * @param damage the amount of damage to be applied
     */
    void bleed(int damage);
}