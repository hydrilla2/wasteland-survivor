package game.ground;
import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.positions.Location;
import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.injector.StatusInjector;
import game.animal.Animal;

/**
 * A type of Ground that represents Meadow environment.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-09-20
 */
public class Meadow extends SpawnableGround {

    /**
     * Number of turns between spawn attempts.
     */
    private final int TURN = 7;

    /**
     * Probability (in percentage) that an animal will spawn when the turn condition is met.
     */
    private final int PROBABILITY_TO_BE_SPAWN = 50;


    /**
     * Constructor that create a new Meadow ground tile.
     */
    public Meadow() {
        super('w', "Meadow");
        this.addStatus(StatusInjector.getSpawningStatus(this, TURN, PROBABILITY_TO_BE_SPAWN));
    }

    /**
     * Spawns an {@link Animal} from the internal pool if the tile is unoccupied.
     * <p>
     * This method is invoked by the {@link game.status.Spawning} system when
     * the probabilistic spawning condition is satisfied.
     * </p>
     *
     * @param location the {@link Location} where the animal will be spawned
     */
    @Override
    public void spawnAnimal(Location location){
        int randomNum = RNG.nextInt(inventory.size());

        Animal spawnedAnimal = inventory.get(randomNum).copy();

        try {
            location.addActor(spawnedAnimal);
            spawnedAnimal.enableAbility(AbilityInjector.getConsumer());
            spawnedAnimal.addBehaviour(1, BehaviourInjector.getConsumeBehaviour());
            display.println(spawnedAnimal + " has been spawned at " + this.getClass().getSimpleName()
                    + " in " + location);

        } catch (GameEngineException e) {
            display.println("Can't spawn animals because the Cave is occupied!!");
        }
    }
}