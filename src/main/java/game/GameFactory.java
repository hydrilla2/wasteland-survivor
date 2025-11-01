package game;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.positions.*;
import game.animal.*;
import game.interfaces.Spawnable;
import game.item.Bedroll;
import game.item.Bottle;
import game.item.TeleportCube;
import game.interfaces.Teleportable;
import game.weapon.Axe;
import game.weapon.Bow;
import game.weapon.Torch;
import game.zombies.Zombie;
import game.zombies.ZombieTank;

import java.util.List;

/**
 * Factory helper for creating and wiring common game objects used by the
 * {@link game.Earth} world.
 *
 * <p>
 * This class provides a small set of focused static helpers that centralise
 * the creation of the player with starter items,
 * the wiring of teleport locations,
 * and placement of animals on a map.
 * It is intentionally lightweight and acts as a facade
 * over lower-level construction logic.
 * </p>
 *
 * @author Tan Le Han
 * @version 1.0
 * @since 2025-09-26
 */
public final class GameFactory {

    /**
     * Private constructor to prevent instantiation.
     */
    private GameFactory() {}

    /**
     * Create a {@link Player} instance with a default starter inventory.
     *
     * <p>
     * The created player will be given:
     * <ul>
     *   <li>a {@link Bedroll}</li>
     *   <li>a {@link Bottle}</li>
     *   <li>a {@link TeleportCube} already preconfigured with the provided
     *       forest and plains locations</li>
     * </ul>
     * </p>
     *
     * @param forest the forest {@link GameMap} whose coordinates will be used
     *               to configure the player's teleport cube
     * @param plains the plains {@link GameMap} whose coordinates will be used
     *               to configure the player's teleport cube
     * @return a fully initialised {@link Player} ready to be added to a map
     */
    public static Player createPlayerWithStarterItems(GameMap forest, GameMap plains) {
        Player player = new Player("Explorer", 'ඞ', 1000000);
        player.addItemToInventory(new Bedroll());
        player.addItemToInventory(new Bottle());

//        TeleportCube teleportCube = new TeleportCube();
//        teleportCube.addLocation(forest.at(10, 0));
//        teleportCube.addLocation(plains.at(10, 0));
//        player.addItemToInventory(teleportCube);

        // Give player weapons to test REQ3 mechanics
        player.addItemToInventory(new Axe());
        player.addItemToInventory(new Torch());
        player.addItemToInventory(new Bow());

        return player;
    }

    /**
     * Register teleport destinations for the teleport-capable ground tiles
     * present on the provided maps.
     *
     * <p>
     * The method locates teleport-capable ground instances at fixed
     * coordinates (currently hard-coded) and registers additional destination
     * locations for them. If the ground at the expected coordinate does not
     * implement {@link Teleportable}, a {@link ClassCastException} will be
     * thrown at runtime.
     * </p>
     *
     * @param forest the forest {@link GameMap} containing source teleport tiles & possible destinations
     * @param plains the plains {@link GameMap} containing source teleport tiles & possible destinations
     * @throws NullPointerException if either {@code forest} or {@code plains} is null
     */
    public static void registerTeleportLocations(GameMap forest, GameMap plains) {
        Location doorLocation1 = forest.at(1,0);
        Teleportable teleDoor1 = doorLocation1.getGroundAs(Teleportable.class);
        teleDoor1.addLocation(forest.at(10, 9));
        teleDoor1.addLocation(plains.at(5, 5));

        Location circleLocation1 = forest.at(1,2);
        Teleportable teleCircle1 = circleLocation1.getGroundAs(Teleportable.class);
        teleCircle1.addLocation(forest.at(7, 7));
        teleCircle1.addLocation(plains.at(0,0));

        Location doorLocation2 = plains.at(1,0);
        Teleportable teleDoor2 = doorLocation2.getGroundAs(Teleportable.class);
        teleDoor2.addLocation(forest.at(0, 0));
        teleDoor2.addLocation(plains.at(0, 0));

        Location circleLocation2 = plains.at(1,2);
        Teleportable teleCircle2 = circleLocation2.getGroundAs(Teleportable.class);
        teleCircle2.addLocation(forest.at(0, 0));
        teleCircle2.addLocation(plains.at(0, 0));
    }

    /**
     * Registers animals for spawning across all spawnable ground types on both maps.
     * <p>
     * This method links each {@link Spawnable} ground instance (e.g., {@code Tundra}, {@code Cave},
     * {@code Meadow}, {@code Swamp}) with the appropriate animal species based on biome type.
     * </p>
     *
     * <p><b>Spawn Mapping:</b></p>
     * <ul>
     *   <li>Tundra → Bears, Wolves, or Crocodiles</li>
     *   <li>Cave → Bears, Deer, Wolves</li>
     *   <li>Meadow → Deer, Bears, or Crocodiles</li>
     *   <li>Swamp → Crocodiles and Deer (poisoned on spawn)</li>
     * </ul>
     *
     * @param forest the forest {@link GameMap} containing various spawnable grounds
     * @param plains the plains {@link GameMap} containing various spawnable grounds
     */
    public static void registerSpawnAnimals(GameMap forest, GameMap plains) {
        Location locationOfTundraAtForest = forest.at(3,1);
        Spawnable tundra1 = locationOfTundraAtForest.getGroundAs(Spawnable.class);
        if (tundra1 != null){
            tundra1.addCreature(new Bear());
        }

        Location locationOfCaveAtForest = forest.at(6,1);
        Spawnable cave1 = locationOfCaveAtForest.getGroundAs(Spawnable.class);
        if (cave1 != null){
            //cave1.addCreature(new Bear());
            //cave1.addCreature(new Deer());
            cave1.addCreature(new Wolf());
        }

        Location locationOfMeadowAtForest = forest.at(9,1);
        Spawnable meadow1 = locationOfMeadowAtForest.getGroundAs(Spawnable.class);
        if (meadow1 != null){
            meadow1.addCreature(new Deer());
            //meadow1.addCreature(new Crocodile());
        }

        Location locationOfSwampAtForest = forest.at(12,1);
        Spawnable swamp1 = locationOfSwampAtForest.getGroundAs(Spawnable.class);
        if (swamp1 != null){
            swamp1.addCreature(new Deer());
            //swamp1.addCreature(new Crocodile());
        }

        Location locationOfTundraAtPlains = plains.at(0,3);
        Spawnable tundra2 = locationOfTundraAtPlains.getGroundAs(Spawnable.class);
        if (tundra2 != null){
            tundra2.addCreature(new Wolf());
            tundra2.addCreature(new Crocodile());

        }

        Location locationOfCaveAtPlains = plains.at(2,0);
        Spawnable cave2 = locationOfCaveAtPlains.getGroundAs(Spawnable.class);
        if (cave2 != null){
            cave2.addCreature(new Bear());
            cave2.addCreature(new Wolf());
        }

        Location locationOfMeadowAtPlains = plains.at(10,2);
        Spawnable meadow2 = locationOfMeadowAtPlains.getGroundAs(Spawnable.class);
        if (meadow2 != null){
            meadow2.addCreature(new Deer());
            meadow2.addCreature(new Bear());
        }

        Location locationOfSwampAtPlains = plains.at(1,6);
        Spawnable swamp2 = locationOfSwampAtPlains.getGroundAs(Spawnable.class);
        if (swamp2 != null){
            swamp2.addCreature(new Crocodile());
        }


    }


    /**
     * Place a set of animals on the provided forest map at pre-defined
     * coordinates.
     *
     * <p>
     * This helper populates the {@code forest} map with several {@link Animal}
     * instances such as {@link Deer}, {@link Wolf}, and {@link Bear}. This is
     * primarily intended as a convenience for world construction and tests.
     * </p>
     *
     * @param forest the {@link GameMap} to populate with animals
     * @throws Exception if adding any of the actors fails (propagates exceptions
     *                   thrown by {@link GameMap#addActor})
     * @throws NullPointerException if {@code forest} is null
     */
    public static void placeAnimals(GameMap forest) throws Exception {
        Animal deer = new Deer();
        forest.at(2, 2).addActor(deer);
        Animal wolf = new Wolf();
        forest.at(8, 2).addActor(wolf);
        Animal bear= new Bear();
        forest.at(10, 2).addActor(bear);
        Animal deer2 = new Deer();
        forest.at(5, 3).addActor(deer2);
        Animal wolf2 = new Wolf();
        forest.at(18, 2).addActor(wolf2);
        Animal bear2= new Bear();
        forest.at(20, 5).addActor(bear2);
        Animal deer3 = new Deer();
        forest.at(35, 9).addActor(deer3);
        Animal wolf3 = new Wolf();
        forest.at(19, 8).addActor(wolf3);
        Animal bear3= new Bear();
        forest.at(30, 2).addActor(bear3);
    }

    public static void placeZombieWithAnimals(GameMap forest) throws GameEngineException {
        Zombie zombietank = new ZombieTank();
        forest.at(5,5).addActor(zombietank);
//        forest.at(5,4).addActor(new Deer());
        List<Exit> zombieexits = forest.at(5,5).getExits();
        for (Exit exit : zombieexits){
            //test <200 max hp can turn into infector zombie
            exit.getDestination().addActor(new Bear());
            //test 200 max hp can turn into tank zombie
            //exit.getDestination().addActor(new Deer());
        }
    }
}
