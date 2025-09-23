package game;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.ability.Abilities;
import game.animal.Animal;
import game.animal.Bear;
import game.animal.Deer;
import game.animal.Wolf;
import game.injector.BehaviourInjector;

public class MeadowSpawner extends CreatureSpawner{

    private int counter;

    public MeadowSpawner(){
        super(50, 7);
        this.counter = 0;
    }

    @Override
    public Animal animalToBeSpawned(){
        if (counter > 0 && counter % turn == 0 && RNG.nextInt(100) < probabilityToBeSpawn){
            Animal spawnedAnimal =  this.spawnCreature();
            spawnedAnimal.enableAbility(Abilities.CONSUMER);
            spawnedAnimal.addBehaviour(1, BehaviourInjector.getConsumeBehaviour());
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
