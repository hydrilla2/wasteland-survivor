package game.ground;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.positions.Location;
import game.injector.StatusInjector;
import game.animal.Animal;
import java.util.Random;
import java.util.ArrayList;


/**
 * A terrain type representing a dark {@code Cave} that can spawn animals.
 * <p>
 * The {@code Cave} extends {@link SpawnableGround}, enabling it to automatically
 * spawn animals over time according to configurable turn intervals and spawn probabilities.
 * Caves typically act as natural shelters or lairs for certain species (e.g., bears, bats),
 * and thus always attempt to spawn animals at a 100% probability whenever the interval elapses.
 * </p>
 *
 * @author NG MING JUN
 * @version 1.0
 * @since 2025-09-20
 */
public class Cave extends SpawnableGround {

    /**
     * Constructor for the Cave terrain.
     * <p>
     * Displays as 'C' on the map.
     * </p>
     */
    public Cave() {
        super('C', "Cave",5, 100);

    }

    /**
     * Attempts to spawn a new {@link Animal} from the cave’s internal pool.
     * <p>
     * This method is automatically invoked by the tick
     * system whenever the spawn timer elapses. It randomly selects an animal
     * from the cave’s {@code inventory}, deep-copies it, and adds it to the
     * current {@link Location}. If the tile is already occupied, the spawning
     * attempt fails gracefully, outputting a message to the console.
     * </p>
     *
     * @param location the {@link Location} where the new animal will be spawned
     */
    @Override
    public void spawnAnimal(Location location){

        int randomNum = RNG.nextInt(inventory.size());

        Animal spawnedAnimal = inventory.get(randomNum).copy();

        try {
            location.addActor(spawnedAnimal);
            display.println(spawnedAnimal + " has been spawned at " + this.getClass().getSimpleName() + " in " + location);

        } catch (GameEngineException e) {
            display.println("Can't spawn animals because the Cave is occupied!!");
        }
    }
}
