package game.ground;
import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.spawner.MeadowSpawner;
import game.animal.Animal;
import game.interfaces.Spawnable;

/**
 * A type of Ground that represents Meadow environment.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-09-20
 */
public class Meadow extends Ground implements Spawnable {

    /**
     * Responsible for deciding which animal can spawn in this meadow.
     */
    private final MeadowSpawner meadowSpawner = new MeadowSpawner();

    /**
     * Constructor that create a new Meadow ground tile.
     */
    public Meadow() {
        super('w', "Meadow");
    }

    /**
     * Add an animal to the internal creature pool managed by this meadow's
     * meadowSpawner.
     *
     * @param spawnableAnimal   the Animal to add
     */
    @Override
    public void addCreature(Animal spawnableAnimal){
        meadowSpawner.addCreature(spawnableAnimal);
    }

    /**
     * Called once per turn to update the meadow's state.
     *
     * @param currentLocation The location of the Ground
     */
    @Override
    public void tick(Location currentLocation){

        meadowSpawner.tick();
        Actor spawnedAnimal = spawnAnimal();
        if (spawnedAnimal != null) {

            try {
                currentLocation.addActor(spawnedAnimal);
                System.out.println(spawnedAnimal + " has been spawned at " + this.getClass().getSimpleName() + " in " + currentLocation);

            } catch (GameEngineException e) {
                System.out.println("Can't spawn animals because the meadow is " +
                        "occupied!!");
            }
        }
    }

    /**
     * Determine which animal should be spawned this tick.
     *
     * @return  the animal to be spawned,
     *          null if no animal should spawn
     */
    @Override
    public Animal spawnAnimal(){
        return meadowSpawner.animalToBeSpawned();
    }
}