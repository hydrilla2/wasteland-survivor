package game.ground;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.TundraSpawner;
import game.animal.Animal;
import game.interfaces.Spawnable;

public class Tundra extends Ground implements Spawnable {

    private final TundraSpawner tundraSpawner = new TundraSpawner();

    public Tundra() {
        super('_', "Tundra");
    }

    @Override
    public void addCreature(Animal spawnableAnimal){
        tundraSpawner.addCreature(spawnableAnimal);
    }

    @Override
    public void tick(Location currentLocation){

        Actor spawnedAnimal = spawnAnimal();
        if (spawnedAnimal == null) return; // nowhere to put it, skip this turn

        try {
            currentLocation.addActor(spawnedAnimal);
            System.out.println(spawnedAnimal + " has been spawned at " + this.getClass().getSimpleName());

        } catch (edu.monash.fit2099.engine.GameEngineException e) {
            System.out.println("Can't spawn animals because the tundra is occupied!!");
        }
        super.tick(currentLocation);

    }

    @Override
    public Animal spawnAnimal(){
        return tundraSpawner.animalToBeSpawned();
    }

    @Override
    public void addCreature(Animal spawnableAnimal){
        tundraSpawner.addCreature(spawnableAnimal);
    }
}
