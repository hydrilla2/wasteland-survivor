package game;

import edu.monash.fit2099.engine.actors.Actor;
import game.ability.Abilities;
import game.animal.Animal;

import java.util.ArrayList;

public abstract class CreatureSpawner {

    protected double probabilityToBeSpawn;

    protected int turn;

    protected int counter;
    protected static final java.util.Random RNG = new java.util.Random();

    protected ArrayList<Animal> spawnableAnimal = new ArrayList<>();

    public CreatureSpawner(double probabilityToBeSpawn, int turn){
        this.probabilityToBeSpawn = probabilityToBeSpawn;
        this.turn = turn;
    }

    public void addCreature(Animal animal){
        if (animal.hasAbility(Abilities.CAN_SPAWN)){
            spawnableAnimal.add(animal);
        }
    }

    public abstract Actor animalToBeSpawned();

    protected abstract Animal spawnCreature();

    public abstract void tick();

}
