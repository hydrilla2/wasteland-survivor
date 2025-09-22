package game.ground;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.CaveSpawner;
import game.CreatureSpawner;
import game.TundraSpawner;
import game.animal.Animal;
import game.interfaces.Spawnable;

public class Cave extends Ground implements Spawnable {

    private final CaveSpawner caveSpawner = new CaveSpawner();

    public Cave() {
        super('C', "Cave");
    }

    @Override
    public void addCreature(Animal spawnableAnimal){
        caveSpawner.addCreature(spawnableAnimal);
    }


    @Override
    public void tick(Location currentLocation){

        caveSpawner.tick();
        Actor spawnedAnimal = spawnAnimal();
        if (spawnedAnimal == null) return; // nowhere to put it, skip this turn

        try {
            currentLocation.addActor(spawnedAnimal);
            System.out.println(spawnedAnimal + " has been spawned at " + this.getClass().getSimpleName());

        } catch (edu.monash.fit2099.engine.GameEngineException e) {
            System.out.println("Can't spawn animals because the Cave is occupied!!");
        }
        super.tick(currentLocation);

    }

    @Override
    public Animal spawnAnimal(){
        return caveSpawner.animalToBeSpawned();
    }
}
