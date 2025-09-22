package game;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.ability.Abilities;
import game.animal.Animal;
import game.animal.Bear;
import game.animal.Deer;
import game.animal.Wolf;


public class CaveSpawner extends CreatureSpawner{

    private final int INCREASE_MAX_HEALTH_POINT = 10;

    private int counter;
    public CaveSpawner(){
        super(5, 5);
        this.counter = 0;
    }

    @Override
    public Animal animalToBeSpawned(){
        if (counter % turn == 0){
            Animal spawnedAnimal =  this.spawnCreature();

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
