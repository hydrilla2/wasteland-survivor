package game.interfaces;

import game.animal.Animal;

public interface Spawnable {

    public Animal spawnAnimal();

    public void addCreature(Animal spawnableAnimal);
}
