package game.spawner;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.animal.Animal;
import game.injector.AbilityInjector;

/**
 * A spawner that generates animals specific to Tundra environments.
 * <p>
 * The {@code TundraSpawner} attempts to spawn an animal every tick
 * with a configurable probability (default: 5%). Spawned animals
 * gain tundra-specific adaptations:
 * </p>
 *
 * @author NG MING JUN
 * @version 1.0
 * @since 2025-09-26
 */
public class TundraSpawner extends CreatureSpawner{

    /**
     * Amount of health bonus granted to tundra animals.
     */
    private final int INCREASE_MAX_HEALTH_POINT = 10;

    /**
     * Constructs a new {@code TundraSpawner}.
     * <p>
     * Uses a spawn probability of 5% and checks for spawning every tick.
     * </p>
     */
    public TundraSpawner(){
        super(5, 1);
    }

    /**
     * Attempts to spawn a tundra-adapted animal this tick.
     * <p>
     * Each tick, a random roll is made against the spawn probability.
     * If successful, a new animal is created with cold resistance and
     * increased health.
     * </p>
     *
     * @return a newly spawned tundra-adapted {@link Animal}, or {@code null}
     *         if no animal is spawned
     */
    @Override
    public Animal animalToBeSpawned(){
        if (RNG.nextInt(100) < probabilityToBeSpawn){
            Animal spawnedAnimal =  this.spawnCreature();
            spawnedAnimal.enableAbility(AbilityInjector.getColdResistant());
            spawnedAnimal.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.UPDATE, spawnedAnimal.getMaximumAttribute(BaseAttributes.HEALTH)+INCREASE_MAX_HEALTH_POINT);

            return spawnedAnimal;

        }else{
            return null;
        }
    }

    /**
     * Randomly selects a registered spawnable animal and creates
     * a copy of it.
     *
     * @return a new {@link Animal} instance
     */
    @Override
    protected Animal spawnCreature(){
        int randomNum = RNG.nextInt(spawnableAnimal.size());
        return spawnableAnimal.get(randomNum).copy();
    }

    /**
     * Increase the internal turn counter.
     */
    @Override
    public void tick(){
        counter++;
    }

}
