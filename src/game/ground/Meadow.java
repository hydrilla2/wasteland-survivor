package game.ground;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.spawner.MeadowSpawner;
import game.animal.Animal;
import game.interfaces.Spawnable;

public class Meadow extends Ground implements Spawnable {

    private final MeadowSpawner meadowSpawner = new MeadowSpawner();

    public Meadow() {
        super('w', "Meadow");
    }

    @Override
    public void addCreature(Animal spawnableAnimal){
        meadowSpawner.addCreature(spawnableAnimal);
    }

    @Override
    public void tick(Location currentLocation){

        Actor spawnedAnimal = spawnAnimal();
        if (spawnedAnimal != null) {

            try {
                currentLocation.addActor(spawnedAnimal);
                System.out.println(spawnedAnimal + " has been spawned at " + this.getClass().getSimpleName() + " in " + currentLocation);

            } catch (edu.monash.fit2099.engine.GameEngineException e) {
                System.out.println("Can't spawn animals because the meadow is " +
                        "occupied!!");
            }
            super.tick(currentLocation);
        }
    }

    @Override
    public Animal spawnAnimal(){
        return meadowSpawner.animalToBeSpawned();
    }
}