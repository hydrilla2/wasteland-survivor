package game.ground;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.spawner.CaveSpawner;
import game.animal.Animal;
import game.interfaces.Spawnable;


/**
 * A terrain type representing a Cave that can spawn animals.
 * <p>
 * The Cave uses a {@link CaveSpawner} to manage which animals can be spawned
 * and when. Each game tick, the Cave attempts to spawn a new animal at its
 * location, provided the location is not already occupied.
 * </p>
 *
 * @author NG MING JUN
 * @version 1.0
 * @since 2025-09-20
 */
public class Cave extends Ground implements Spawnable {

    /**
     * Responsible for deciding which animal can spawn in this CAVE.
     */
    private final CaveSpawner caveSpawner = new CaveSpawner();

    /**
     * Constructor for the Cave terrain.
     * <p>
     * Displays as 'C' on the map.
     * </p>
     */
    public Cave() {
        super('C', "Cave");
    }

    /**
     * Registers a new animal that this Cave may spawn in the future.
     *
     * @param spawnableAnimal the animal type to add to the list of possible spawns
     */
    @Override
    public void addCreature(Animal spawnableAnimal){
        caveSpawner.addCreature(spawnableAnimal);
    }


    /**
     * Called once per game tick. Updates the internal {@link CaveSpawner},
     * and attempts to spawn an animal at this Cave’s location.
     * @param currentLocation the {@link Location} of this Cave on the game map
     */
    @Override
    public void tick(Location currentLocation){

        caveSpawner.tick();
        Actor spawnedAnimal = spawnAnimal();
        if (spawnedAnimal == null) return; // nowhere to put it, skip this turn

        try {
            currentLocation.addActor(spawnedAnimal);
            System.out.println(spawnedAnimal + " has been spawned at " + this.getClass().getSimpleName() + " in " + currentLocation);

        } catch (GameEngineException e) {
            System.out.println("Can't spawn animals because the Cave is occupied!!");
        }
    }

    /**
     * Retrieves the next animal to be spawned, as determined by the {@link CaveSpawner}.
     *
     * @return an {@link Animal} to spawn, or {@code null} if no animal should be spawned this tick
     */
    @Override
    public Animal spawnAnimal(){
        return caveSpawner.animalToBeSpawned();
    }
}
