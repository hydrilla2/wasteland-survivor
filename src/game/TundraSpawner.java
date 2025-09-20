package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.ability.Abilities;
import game.animal.Animal;
import game.animal.Bear;
import game.animal.Deer;
import game.animal.Wolf;
import game.attribute.Attribute;

public class TundraSpawner extends CreatureSpawner{

    private final int INCREASE_MAX_HEALTH_POINT = 10;
    public TundraSpawner(){
        super(5, 1);
        addCreature(new Deer());
        addCreature(new Bear());
        addCreature(new Wolf());

    }


    @Override
    public Animal animalToBeSpawned(){
        if (RNG.nextInt(100) < probabilityToBeSpawn){
            Animal spawnedAnimal =  this.spawnCreature(probabilityToBeSpawn, turn);
            spawnedAnimal.enableAbility(Abilities.COLD_RESISTANT);
            spawnedAnimal.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.UPDATE, spawnedAnimal.getMaximumAttribute(BaseAttributes.HEALTH)+INCREASE_MAX_HEALTH_POINT);

            return spawnedAnimal;

        }else{
            return spawnableAnimal.get(0);
        }

    }


    @Override
    protected Animal spawnCreature(double probabilityToBeSpawn, int turn){
        int randomNum = RNG.nextInt(spawnableAnimal.size());
        return spawnableAnimal.get(randomNum);
    }
}
