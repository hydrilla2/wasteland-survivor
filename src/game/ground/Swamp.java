package game.ground;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.animal.Animal;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;
import game.injector.StatusInjector;
import game.interfaces.Spawnable;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Swamp extends Ground implements Spawnable {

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
     * Probability (in percentage) that an animal will spawn at each spawn check.
     * Set to {@code 100}, meaning animals always spawn when the turn condition is met.
     */
    private final int PROBABILITY_TO_BE_SPAWN = 50;

    /**
     * Constructs a {@code SpawnableGround} tile with a visual representation and name.
     *
     * @param displayChar the character symbol representing this ground on the map
     * @param name        the textual name of the ground (e.g. "Meadow", "Cave")
     */
    public Swamp() {
        super('~', "Swamp");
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
            spawnedAnimal.addStatus(StatusInjector.getPoissonateStatus(spawnedAnimal,10,5));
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

    public boolean isActorAround(Location location){
        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();
            return adjacent.containsAnActor();

        }
        return false;
    }
}
