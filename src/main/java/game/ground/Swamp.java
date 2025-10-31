package game.ground;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.animal.Animal;
import game.injector.StatusInjector;
import game.interfaces.Spawnable;
import java.util.ArrayList;
import java.util.Random;

/**
 * Represents a {@code Swamp} ground type that can spawn poisoned animals when actors are nearby.
 * <p>
 * The Swamp acts as a hazardous spawning ground where toxic conditions affect every creature
 * born from it. Animals spawned here begin with the {@code PoisonateStatus}, which causes them
 * to take periodic damage over a defined number of turns.
 * </p>
 *
 * <p><b>Spawning Behaviour:</b></p>
 * <ul>
 *   <li>Swamp checks every turn whether any actor is within its surrounding area.</li>
 *   <li>If at least one actor is detected nearby, a spawn attempt occurs.</li>
 *   <li>Each spawn attempt has a 50% success chance.</li>
 *   <li>Spawned animals are automatically inflicted with poison for 10 turns (5 HP damage per turn).</li>
 * </ul>
 *
 * @author NG MING JUN
 * @version 1.0
 * @since 2025-10-31
 */
public class Swamp extends Ground implements Spawnable {

    /** Internal pool of animal templates that this swamp can spawn. */
    protected ArrayList<Animal> inventory = new ArrayList();

    /** Random number generator used for selecting animals during spawn events. */
    protected Random RNG = new Random();

    /**
     * Display instance used to output spawn messages to the console.
     */
    protected final Display display = new Display();

    /*
    The poison damage applied to the surrounding actors when animals are spawned
     */
    protected final int POISON_DAMAGE = 5;

    /*
    The duration of the poison effect
     */
    protected final int POISON_DURATION = 10;

    /**
     * Number of turns between spawn attempts.
     */
    protected final int TURN = 1;


    /**
     * Probability (in percentage) that an animal will spawn at each spawn check.
     * Set to {@code 100}, meaning animals always spawn when the turn condition is met.
     */
    private final int PROBABILITY_TO_BE_SPAWN = 50;

    /**
     * Constructs a {@code Swamp} ground tile with the '~' display character and name "Swamp".
     */
    public Swamp() {
        super('~', "Swamp");
    }

    /**
     * Adds an animal template to the swamp’s internal inventory for potential spawning.
     *
     * @param spawnableAnimal the {@link Animal} to add to this swamp’s spawn pool
     */
    @Override
    public void addCreature(Animal spawnableAnimal){
        inventory.add(spawnableAnimal);
    }

    /**
     * Randomly spawns an {@link Animal} from the swamp’s internal inventory at the given location.
     * <p>
     * This method selects a random animal from the {@code inventory}, creates a deep copy,
     * and attempts to add it to the map. If the location is already occupied, spawning fails
     * gracefully with a console message.
     * </p>
     * @param location the {@link Location} where the animal should be spawned
     */
    @Override
    public void spawnAnimal(Location location){

        int randomNum = RNG.nextInt(inventory.size());

        Animal spawnedAnimal = inventory.get(randomNum).copy();


        try {
            location.addActor(spawnedAnimal);
            spawnedAnimal.applySpawningEffect(location);
            spawnedAnimal.addStatus(StatusInjector.getPoissonateStatus(spawnedAnimal,POISON_DURATION,POISON_DAMAGE));
            display.println(spawnedAnimal + " has been spawned at " + this.getClass().getSimpleName()
                    + " in " + location);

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
        if(isActorAround(location) && isSpawned()){
            this.spawnAnimal(location);
        }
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

    /**
     * Checks whether there is at least one actor in the tiles surrounding this swamp.
     *
     * @param location the {@link Location} where the swamp resides
     * @return {@code true} if any adjacent tile contains an actor, {@code false} otherwise
     */
    public boolean isActorAround(Location location){
        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();
            if (adjacent.containsAnActor()) {
                return true;
            }
        }
        return false;
    }
}
