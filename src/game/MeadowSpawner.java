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

    private int counter = 0;

    public MeadowSpawner(){
        super(50, 7);
        addCreature(new Deer());
        addCreature(new Bear());
        addCreature(new Wolf());
    }

    @Override
    public Animal animalToBeSpawned(){
        counter += 1;
        if (counter == turn && RNG.nextInt(100) < probabilityToBeSpawn){
            counter = 0;

            Animal spawnedAnimal =  this.spawnCreature(probabilityToBeSpawn, turn);
            spawnedAnimal.enableAbility(Abilities.CONSUMER);
            spawnedAnimal.addBehaviour(1, BehaviourInjector.getConsumeBehaviour());
            return spawnedAnimal;
        }else{
            return null;
        }

    }


    @Override
    protected Animal spawnCreature(double probabilityToBeSpawn, int turn){
        int randomNum = RNG.nextInt(spawnableAnimal.size());
        return spawnableAnimal.get(randomNum).copy();
    }
}
