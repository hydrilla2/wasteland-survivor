package game.ground;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.positions.Location;
import game.injector.StatusInjector;
import game.animal.Animal;
import java.util.Random;
import java.util.ArrayList;


/**
 * A terrain type representing a dark {@code Cave} that can spawn animals.
 * <p>
 * The {@code Cave} extends {@link SpawnableGround}, enabling it to automatically
 * spawn animals over time according to configurable turn intervals and spawn probabilities.
 * Caves typically act as natural shelters or lairs for certain species (e.g., bears, bats),
 * and thus always attempt to spawn animals at a 100% probability whenever the interval elapses.
 * </p>
 *
 * @author NG MING JUN
 * @version 1.0
 * @since 2025-09-20
 */
public class Cave extends SpawnableGround {

    /**
     * Collection of animal types that this cave may spawn.
     */
    private ArrayList<Animal> inventory = new ArrayList();

    /**
     * Number of turns between spawn attempts.
     */
    private final int TURN = 5;

    /**
     * Probability (in percentage) that an animal will spawn at each spawn check.
     * Set to {@code 100}, meaning animals always spawn when the turn condition is met.
     */
    private final int PROBABILITY_TO_BE_SPAWN = 100;

    /**
     * Random number generator used for selecting which animal to spawn.
     */
    private Random RNG = new Random();

    /**
     * Constructor for the Cave terrain.
     * <p>
     * Displays as 'C' on the map.
     * </p>
     */
    public Cave() {
        super('C', "Cave");
        this.addStatus(StatusInjector.getSpawningStatus(this, TURN, PROBABILITY_TO_BE_SPAWN));
    }

    /**
     * Registers a new animal that this Cave may spawn in the future.
     *
     * @param spawnableAnimal the animal type to add to the list of possible spawns
     */
    public void addCreature(Animal spawnableAnimal){
        inventory.add(spawnableAnimal);
    }

    /**
     * Attempts to spawn a new {@link Animal} at the cave’s current location.
     * <p>
     * This method is invoked automatically by the {@link game.status.Spawning}
     * system when the spawn condition is met. The cave selects a random animal
     * from its inventory, clones it, and places it in the map if the tile is free.
     * </p>
     *
     * @param location the {@link Location} where the new animal will be spawned
     */
    @Override
    public void spawnAnimal(Location location){

        int randomNum = RNG.nextInt(inventory.size());

        Animal spawnedAnimal = inventory.get(randomNum).copy();

        try {
            location.addActor(spawnedAnimal);
            display.println(spawnedAnimal + " has been spawned at " + this.getClass().getSimpleName() + " in " + location);

        } catch (GameEngineException e) {
            display.println("Can't spawn animals because the Cave is occupied!!");
        }
    }
}
