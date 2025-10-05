package game.spawner;

import game.animal.Animal;

/**
 * A spawner that generates animals specific to Cave environments.
 *
 * <p>
 * The probability parameter from {@link CreatureSpawner} is set to 100%
 * in this implementation, meaning an animal is always spawned whenever
 * the turn condition is satisfied.
 * </p>
 *
 * @author NG MING JUN
 * @version 1.0
 * @since 2025-09-21
 */
public class CaveSpawner extends CreatureSpawner{

    /**
     * Counter to track how many ticks have passed since creation.
     */
    private int counter;

    /**
     * Constructs a new {@code CaveSpawner}.
     * <p>
     * Uses a 100% probability and a spawn interval of 5 turns.
     * </p>
     */
    public CaveSpawner(){
        super(100, 5);
        this.counter = 0;
    }

    /**
     * Determines if an animal should be spawned on this tick.
     *
     * @return a newly spawned {@link Animal} if conditions are met,
     *         or {@code null} if no animal is spawned
     */
    @Override
    public Animal animalToBeSpawned(){
        if (counter > 0 && counter % turn == 0){
            Animal spawnedAnimal =  this.spawnCreature();

            return spawnedAnimal;

        }else{
            return null;
        }
    }

    /**
     * Selects a random animal from the list of registered spawnable animals
     * and returns a fresh copy of it.
     *
     * @return a new {@link Animal} instance
     */
    @Override
    protected Animal spawnCreature(){
        int randomNum = RNG.nextInt(spawnableAnimal.size());
        return spawnableAnimal.get(randomNum).copy();
    }

    /**
     * Increase the spawner's counter by one tick.
     */
    @Override
    public void tick(){
        counter++;
    }
}
