package game.interfaces;

/**
 * Represents the object that can be burned
 *
 * The code is adapted from edu.monash.fit2099.demo.mars.capabilities.Flammable
 */

public interface Flammable {

    /**
     * Applies burn damage to this object.
     *
     * @param damage the amount of damage to be applied
     */
    void burn(int damage);
}
