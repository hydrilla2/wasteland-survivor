package game.ground;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.animal.Animal;
import game.injector.AbilityInjector;
import game.interfaces.Spawnable;

import java.util.ArrayList;
import java.util.Random;

/**
 * Represents a {@code Tundra} ground type that can spawn cold-resistant animals.
 * <p>
 * The Tundra is a harsh environment that periodically spawns animals from its internal
 * inventory. Animals spawned here receive additional maximum health points and are
 * automatically granted the {@code ColdResistant} ability to reflect their adaptation
 * to freezing conditions.
 * </p>
 *
 * <p><b>Spawning Behaviour:</b></p>
 * <ul>
 *   <li>Every {@code TURN} (1 turn by default), the tundra performs a spawn check.</li>
 *   <li>If a random roll is less than {@code PROBABILITY_TO_BE_SPAWN} (30%), a new animal spawns.</li>
 *   <li>The spawned animal receives +10 to its maximum health and gains cold resistance.</li>
 * </ul>
 *
 * @author HNG WEI EN, NG MING JUN
 * @version 4.0
 * @since 2025-09-28
 */
public class Tundra extends Ground implements Spawnable {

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
    protected final int TURN = 1;

    /**
     * Additional maximum health points granted to tundra-spawned animals.
     */
    private final int INCREASE_MAX_HEALTH_POINT = 10;

    /**
     * Probability (in percentage) that an animal will spawn at each spawn check.
     * Set to {@code 100}, meaning animals always spawn when the turn condition is met.
     */
    private final int PROBABILITY_TO_BE_SPAWN =30;

    /**
     * Constructs a {@code Tundra} ground tile with a default visual representation ('_')
     * and name ("Tundra").
     */
    public Tundra() {
        super('_', "Tundra");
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
     * Randomly spawns an {@link Animal} from the tundra’s internal inventory at the given location.
     * <p>
     * This method selects one animal from the inventory, creates a deep copy, and attempts to place
     * it on the map. If the target location is occupied, spawning fails gracefully with an
     * informative console message.
     * </p>
     * <p>
     * The spawned animal automatically gains cold resistance and receives a +10 maximum HP bonus.
     * </p>
     *
     * @param location the {@link Location} where the new animal should appear
     */
    @Override
    public void spawnAnimal(Location location){
        int randomNum = RNG.nextInt(inventory.size());

        Animal spawnedAnimal = inventory.get(randomNum).copy();


        try {
            location.addActor(spawnedAnimal);
            spawnedAnimal.applySpawningEffect(location);
            spawnedAnimal.enableAbility(AbilityInjector.getColdResistant());
            spawnedAnimal.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.UPDATE,
                    spawnedAnimal.getMaximumAttribute(BaseAttributes.HEALTH)+INCREASE_MAX_HEALTH_POINT);
            display.println(spawnedAnimal + " has been spawned at " + this.getClass().getSimpleName()
                    + " in " + location);

        } catch (GameEngineException e) {
            display.println("Can't spawn animals because the Cave is occupied!!");
        }
    }

    /**
     * Invoked once per game turn to update the tundra’s internal counter
     * and perform spawning checks when conditions are met.
     *
     * @param location the {@link Location} where this tundra tile resides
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
