package game.spawner;

import game.animal.Animal;

public class CaveSpawner extends CreatureSpawner{

    private int counter;

    public CaveSpawner(){
        super(100, 5);
        this.counter = 0;
    }

    @Override
    public Animal animalToBeSpawned(){
        if (counter > 0 && counter % turn == 0){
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
