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
     * Constructor that create a new Meadow ground tile.
     */
    public Meadow() {
        super('w', "Meadow",7,50);
    }

    /**
     * Spawns an {@link Animal} from the internal pool if the tile is unoccupied.
     * <p>
     * This method overrides {@link SpawnableGround#spawnAnimal(Location)} to add
     * specific post-spawn behaviour unique to {@code Meadow} creatures. After
     * spawning, the new animal gains the {@code Consumer} ability and
     * {@code ConsumeBehaviour}, allowing it to interact with surrounding food sources.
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