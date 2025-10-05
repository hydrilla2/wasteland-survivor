package game.spawner;

import game.ability.Abilities;
import game.animal.Animal;
import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;

/**
 * A spawner responsible for generating Animal instance.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-09-20
 */
public class MeadowSpawner extends CreatureSpawner{

    /**
     * Keeps track of the number of turns elapsed since creation.
     */
    private int counter;

    /**
     * Constructor.
     */
    public MeadowSpawner(){
        super(50, 7);
        this.counter = 0;
    }

    /**
     * Decides whether an animal should be spawned on this tick.
     *
     * @return  a newly spawned Animal,
     *          null if no spawn occurs
     */
    @Override
    public Animal animalToBeSpawned(){
        if (counter > 0 && counter % turn == 0 && RNG.nextInt(100) < probabilityToBeSpawn){
            Animal spawnedAnimal =  this.spawnCreature();
            spawnedAnimal.enableAbility(AbilityInjector.getConsumer());
            spawnedAnimal.addBehaviour(1, BehaviourInjector.getConsumeBehaviour());
            return spawnedAnimal;

        }else{
            return null;
        }
    }

    /**
     * Randomly selects one of the registered spawnable animals and returns a
     * copy of it.
     *
     * @return  a copy of a randomly chosen Animal from the spawnable pool.
     */
    @Override
    protected Animal spawnCreature(){
        int randomNum = RNG.nextInt(spawnableAnimal.size());
        return spawnableAnimal.get(randomNum).copy();
    }

    /**
     * Increase the internal turn counter by one.
     */
    @Override
    public void tick(){
        counter++;
    }
}
