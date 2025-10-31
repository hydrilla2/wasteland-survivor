package game.ground;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.animal.Animal;
import game.interfaces.Spawnable;

import java.util.ArrayList;
import java.util.Random;

/**
 * Represents a {@code Cave} ground type that periodically spawns animals adapted to dark environments.
 * <p>
 * The Cave acts as a secluded habitat where specific animals are generated every few turns.
 * Animals spawned from caves are typically nocturnal or subterranean, and this class
 * manages their spawning logic and frequency.
 * </p>
 *
 * <p><b>Spawning Behaviour:</b></p>
 * <ul>
 *   <li>Every {@code TURN} (5 turns by default), the cave performs a spawn check.</li>
 *   <li>If the spawn roll (random chance) is successful, a random animal from the cave’s internal
 *       inventory is selected and placed on the map.</li>
 *   <li>The cave guarantees a 100% spawn rate whenever the turn condition is met.</li>
 *   <li>If the target location is already occupied, the spawn attempt fails gracefully.</li>
 * </ul>
 *
 * @author HNG WEI EN, NG MING JUN
 * @version 3.0
 * @since 2025-10-01
 */
public class Cave extends Ground implements Spawnable {

    /**
     * Internal pool of animal templates that this ground can spawn.
     */
    protected ArrayList<Animal> inventory = new ArrayList();

    /**
     * Random number generator used for selecting animals during spawn events.
     */
    protected Random RNG = new Random();

    /**
     * Display instance used to output spawn messages to the console.
     */
    protected final Display display = new Display();

    /**
     * Counter to keep track of the number of turns passed.
     */
    protected int counter;

    /**
     * Number of turns between spawn attempts.
     */
    protected final int TURN = 5;

    /**
     * Probability (in percentage) that an animal will spawn at each spawn check.
     * Set to {@code 100}, meaning animals always spawn when the turn condition is met.
     */
    private final int PROBABILITY_TO_BE_SPAWN = 100;

    /**
     * Constructs a {@code Cave} ground tile with the display character 'C' and name "Cave".
     */
    public Cave() {
        super('C', "Cave");
    }

    /**
     * Add an animal to the internal creature pool managed by this meadow's
     * meadowSpawner.
     *
     * @param spawnableAnimal   the Animal to add
     */
    @Override
    public void addCreature(Animal spawnableAnimal){
        inventory.add(spawnableAnimal);
    }

    /**
     * Randomly spawns an {@link Animal} from the internal pool at the given location.
     * <p>
     * This method selects one animal from the {@code inventory}, creates a deep copy,
     * and attempts to place it on the map. If the target location is occupied,
     * the spawn fails gracefully with a console message.
     * </p>
     *
     * @param location the {@link Location} on which to spawn the new animal
     */
    @Override
    public void spawnAnimal(Location location){
        int randomNum = RNG.nextInt(inventory.size());

        Animal spawnedAnimal = inventory.get(randomNum).copy();

        try {
            location.addActor(spawnedAnimal);
            spawnedAnimal.applySpawningEffect(location);
            display.println(spawnedAnimal + " has been spawned at " + this.getClass().getSimpleName() + " in " + location);

        } catch (GameEngineException e) {
            display.println("Can't spawn animals because the Cave is occupied!!");
        }
    }

    /**
     * Invoked once per game turn to update the ground’s internal counter
     * and perform spawning checks when conditions are met.
     *
     * @param location the {@link Location} where this ground tile resides
     */
    @Override
    public void tick(Location location) {
        if (isThisTurn()) {
            if (isSpawned()){
                this.spawnAnimal(location);
            }
        }
        counter++;
    }

    /**
     * Determines whether the current turn satisfies the spawn interval condition.
     *
     * @return {@code true} if the current turn is a multiple of {@code TURN}, {@code false} otherwise
     */
    public boolean isThisTurn(){
        return counter > 0 && counter % TURN == 0;
    }

    /**
     * Determines whether the spawn attempt succeeds this turn
     * based on the configured probability.
     *
     * @return {@code true} if the random roll is less than
     *         {@code PROBABILITY_TO_BE_SPAWN}, {@code false} otherwise
     */
    public boolean isSpawned(){
        return RNG.nextInt(100) < PROBABILITY_TO_BE_SPAWN;
    }
}
