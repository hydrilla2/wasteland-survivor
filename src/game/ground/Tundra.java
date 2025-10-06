package game.ground;
import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.spawner.TundraSpawner;
import game.animal.Animal;
import game.interfaces.Spawnable;

/**
 * A terrain type representing Tundra that can spawn animals.
 * <p>
 * The Tundra uses a {@link TundraSpawner} to manage which animals can
 * be spawned. On each game tick, the Tundra attempts to spawn an animal
 * at its location if it is unoccupied.
 * </p>
 *
 * @author NG MING JUN
 * @version 1.0
 * @since 2025-09-20
 */
public class Tundra extends Ground implements Spawnable {

    /**
     * Responsible for deciding which animal can spawn in this TUNDRA.
     */
    private final TundraSpawner tundraSpawner = new TundraSpawner();

    /**
     * Constructor for the Tundra terrain.
     * <p>
     * Displays as '_' on the game map.
     * </p>
     */
    public Tundra() {
        super('_', "Tundra");
    }

    /**
     * Registers a new animal type that the Tundra may spawn in the future.
     *
     * @param spawnableAnimal the animal type to add to the spawner
     */
    @Override
    public void addCreature(Animal spawnableAnimal){
        tundraSpawner.addCreature(spawnableAnimal);
    }

    /**
     * Called once per game tick. Attempts to spawn an animal using
     * the {@link TundraSpawner}. If an animal is chosen and the
     * location is free, the animal is added to the map.
     * @param currentLocation the location of this Tundra on the game map
     */
    @Override
    public void tick(Location currentLocation){

        Actor spawnedAnimal = spawnAnimal();
        if (spawnedAnimal == null) return; // nowhere to put it, skip this turn

        try {
            currentLocation.addActor(spawnedAnimal);
            System.out.println(spawnedAnimal + " has been spawned at " + this.getClass().getSimpleName() + " in " + currentLocation);

        } catch (GameEngineException e) {
            System.out.println("Can't spawn animals because the tundra is occupied!!");
        }
    }

    /**
     * Retrieves the next animal to be spawned, as determined by the {@link TundraSpawner}.
     *
     * @return an {@link Animal} to spawn, or {@code null} if no animal should spawn this tick
     */
    @Override
    public Animal spawnAnimal(){
        return tundraSpawner.animalToBeSpawned();
    }
}
