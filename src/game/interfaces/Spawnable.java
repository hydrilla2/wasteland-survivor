package game.interfaces;

import game.animal.Animal;

/**
 * This interface represents the ability of an object to spawn and manage
 * Animal instance.
 *
 * @author Ng Ming Jun, Hng Wei En
 * @version 1.0
 * @since 2025-09-20
 */
public interface Spawnable {

    /**
     * Spawns and returns a new Animal.
     *
     * @return  A newly created Animal instance.
     */
    public Animal spawnAnimal();

    /**
     * Adds a creature to the collection of spawned animals.
     *
     * @param spawnableAnimal   the Animal to add
     */
    public void addCreature(Animal spawnableAnimal);
}
