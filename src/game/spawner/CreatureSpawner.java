package game.spawner;

import edu.monash.fit2099.engine.actors.Actor;
import game.ability.Abilities;
import game.animal.Animal;
import game.injector.AbilityInjector;

import java.util.ArrayList;
import java.util.Random;

/**
 * This abstract class is responsible to handle Animal spawning logic in
 * different places (e.g. Tundra, Cave, Meadow)
 *
 * @author Ng Ming Jun, Hng Wei En
 * @version 1.0
 * @since 2025-09-20
 */
public abstract class CreatureSpawner {

    /**
     * Probability of spawning an animal when the spawning condition is checked.
     */
    protected double probabilityToBeSpawn;

    /**
     * The number of turns required between spawn checks.
     */
    protected int turn;

    /**
     * Counter to keep track of the number of turns that have passed.
     */
    protected int counter;

    /**
     * Random number generator for probabilistic spawning.
     */
    protected static final Random RNG = new Random();

    /**
     * List of animal that can be spawned by this spawner.
     */
    protected ArrayList<Animal> spawnableAnimal = new ArrayList<>();

    /**
     * Constructor
     *
     * @param probabilityToBeSpawn  probability of spawning an animal
     * @param turn  the number of turns between spawn attempts
     */
    public CreatureSpawner(double probabilityToBeSpawn, int turn){
        this.probabilityToBeSpawn = probabilityToBeSpawn;
        this.turn = turn;
    }

    /**
     * Adds an animal type to the spawner's list of spawnable animals.
     * Only animals that have the CAN_SPAWN ability are added to the list.
     *
     * @param animal    the animal type to add
     */
    public void addCreature(Animal animal){
        if (animal.hasAbility(AbilityInjector.getCanBeSpawn())){
            spawnableAnimal.add(animal);
        }
    }

    /**
     * Checks if an animal should be spawned during this tick,
     * and returns the newly spawned Actor if applicable.
     *
     * @return  the spawned Actor if applicable,
     *          null otherwise
     */
    public abstract Actor animalToBeSpawned();

    /**
     * Equally spawns a new Animal instance from the available spawnable place.
     *
     * @return  a new Animal instance
     */
    protected abstract Animal spawnCreature();

    /**
     * Update for the internal counter.
     */
    public abstract void tick();

}
