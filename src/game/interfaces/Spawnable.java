package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;
import game.CreatureSpawner;
import game.TundraSpawner;
import game.animal.Animal;

public interface Spawnable {

    public Animal spawnAnimal();

    public void addCreature(Animal spawnableAnimal);
}
