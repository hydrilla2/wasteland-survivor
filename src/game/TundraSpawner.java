package game;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.ability.Abilities;
import game.animal.Animal;
import game.animal.Bear;
import game.animal.Deer;
import game.animal.Wolf;


public class TundraSpawner extends CreatureSpawner{

    private final int INCREASE_MAX_HEALTH_POINT = 10;
    public TundraSpawner(){
        super(5, 1);
    }


    @Override
    public Animal animalToBeSpawned(){
        if (RNG.nextInt(100) < probabilityToBeSpawn){
            Animal spawnedAnimal =  this.spawnCreature();
            spawnedAnimal.enableAbility(Abilities.COLD_RESISTANT);
            spawnedAnimal.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.UPDATE, spawnedAnimal.getMaximumAttribute(BaseAttributes.HEALTH)+INCREASE_MAX_HEALTH_POINT);

            return spawnedAnimal;

        }else{
            return null;
        }

    }


    @Override
    protected Animal spawnCreature(){
        int randomNum = RNG.nextInt(spawnableAnimal.size());
        return spawnableAnimal.get(randomNum).copy();
    }

    @Override
    public void tick(){
        counter++;
    }

}
