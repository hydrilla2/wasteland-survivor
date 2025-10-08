package game.ground;
import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.Location;
import game.injector.AbilityInjector;
import game.injector.StatusInjector;
import game.animal.Animal;

/**
 * A terrain type representing a frigid, snow-covered {@code Tundra}
 * environment capable of spawning cold-resistant animals.
 *
 * <p>
 * This class encapsulates tundra-specific logic while reusing the spawning
 * framework provided by {@link SpawnableGround}, thus promoting modularity
 * and compliance with the <b>Open-Closed Principle (OCP)</b>.
 * </p>
 *
 * @author NG MING JUN
 * @version 2.0
 * @since
 *  2025-9-29
 */
public class Tundra extends SpawnableGround {

    /**
     * Number of turns between consecutive spawn attempts.
     */
    private final int TURN = 1;

    /**
     * Probability (in percentage) that a spawn attempt succeeds
     * when triggered by the {@link game.status.Spawning} status.
     */
    private final int PROBABILITY_TO_BE_SPAWN = 5;

    /**
     * Additional maximum health points granted to tundra-spawned animals.
     */
    private final int INCREASE_MAX_HEALTH_POINT = 10;


    /**
     * Constructor for the Tundra terrain.
     * <p>
     * Displays as '_' on the game map.
     * </p>
     */
    public Tundra() {
        super('_', "Tundra");
        this.addStatus(StatusInjector.getSpawningStatus(this, TURN, PROBABILITY_TO_BE_SPAWN));
    }

    /**
     * Randomly spawns an {@link Animal} instance from this ground's internal pool
     * onto the specified {@link Location}.
     *
     * @param location the {@link Location} at which to spawn the new animal
     */
    @Override
    public void spawnAnimal(Location location){
        int randomNum = RNG.nextInt(inventory.size());

        Animal spawnedAnimal = inventory.get(randomNum).copy();

        try {
            location.addActor(spawnedAnimal);
            spawnedAnimal.enableAbility(AbilityInjector.getColdResistant());
            spawnedAnimal.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.UPDATE,
                    spawnedAnimal.getMaximumAttribute(BaseAttributes.HEALTH)+INCREASE_MAX_HEALTH_POINT);
            display.println(spawnedAnimal + " has been spawned at " + this.getClass().getSimpleName()
                    + " in " + location);

        } catch (GameEngineException e) {
            display.println("Can't spawn animals because the Cave is occupied!!");
        }
    }
}
