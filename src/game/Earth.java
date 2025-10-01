package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.*;
import game.animal.*;
import game.ground.*;
import game.interfaces.Spawnable;
import game.interfaces.Teleportable;
import game.item.TeleportCube;
import game.plant.*;
import game.weapon.Axe;
import game.weapon.Torch;
import game.weapon.Bow;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Represents and builds the Earth-themed world where the player, animals, and plants interact.
 * <p>
 * Responsibilities include:
 * <ul>
 *   <li>Registering ground symbols to their concrete ground types</li>
 *   <li>Constructing one or more maps from ASCII layouts</li>
 *   <li>Placing the player, enemies, and items</li>
 *   <li>Initializing teleportation endpoints and creature spawners</li>
 * </ul>
 * This class is a concrete World configured for the Earth environment.
 *
 * <h2>Usage</h2>
 * Invoke {@code constructWorld()} once from the application entry point, then run the world loop.
 *
 * @author Adrian Kristanto, Tan Ying Bin, Tan Le Han
 * @version 1.0
 * @since 2025-09-10
 */
public class Earth extends World {

    /**
     * Human-readable names for each map, useful for debugging and UI.
     */
    private static final Map<GameMap, String> mapNames = new HashMap<>();

    /**
     * Creates an Earth world bound to the given display.
     *
     * @param display the display used for rendering output
     */
    public Earth(Display display) {
        super(display);
    }

    /**
     * Spawns weapons on the map at random locations
     *
     * @param gameMap the map to spawn weapons on
     */
    private void spawnWeapons(GameMap gameMap) {
        // Spawn some Axes (display char 'p')
        for (int i = 0; i < 3; i++) {
            Location randomLocation = getRandomGroundLocation(gameMap);
            randomLocation.addItem(new game.weapon.Axe());
        }

        // Spawn some Torches (display char 'y')
        for (int i = 0; i < 3; i++) {
            Location randomLocation = getRandomGroundLocation(gameMap);
            randomLocation.addItem(new game.weapon.Torch());
        }

        // Spawn some Bows (display char 'c')
        for (int i = 0; i < 3; i++) {
            Location randomLocation = getRandomGroundLocation(gameMap);
            randomLocation.addItem(new game.weapon.Bow());
        }
    }

    /**
     * Gets a random passable ground location on the map
     *
     * @param gameMap the map to get a location from
     * @return a random location with passable ground
     */
    private Location getRandomGroundLocation(GameMap gameMap) {
        Random random = new Random();
        Location location;
        do {
            int x = random.nextInt(gameMap.getXRange().max());
            int y = random.nextInt(gameMap.getYRange().max());
            location = gameMap.at(x, y);
        } while (!location.getGround().canActorEnter(null) || !location.getItems().isEmpty());

        return location;
    }

    /**
     * Constructs and initializes the game world.
     *
     * Registering ground symbols with their respective ground types
     * Creating the map layout
     * Adding the player at a fixed location
     * Initialising multiple animals across the map
     *
     *
     * @throws Exception if there is an error happens
     */
    public void constructWorld() throws Exception {
        DefaultGroundCreator groundCreator = new DefaultGroundCreator();
        groundCreator.registerGround('.', Snow::new);
        groundCreator.registerGround('T', WildAppleTree::new);
        groundCreator.registerGround('A', HazelnutTree::new);
        groundCreator.registerGround('Y', YewBerryTree::new);
        groundCreator.registerGround('_', Tundra::new);
        groundCreator.registerGround('C', Cave::new);
        groundCreator.registerGround('w', Meadow::new);
        groundCreator.registerGround('#', TeleDoor::new);
        groundCreator.registerGround('O', TeleCircle::new);
        groundCreator.registerGround('^', Fire::new);
        groundCreator.registerGround('+', Dirt::new);

        List<String> map1 = Arrays.asList(
                ".#....................T..........Y......",
                "....T.A.Y..................A............",
                ".O......................................",
                "..............................T.........",
                "...w.....T..............................",
                "................................A.......",
                ".............A................Y.........",
                ".....T...........Y......................",
                "..............A..........Y..............",
                ".._....C................................"
        );

        GameMap gameMap1 = new GameMap("Forest", groundCreator, map1);
        this.addGameMap(gameMap1);
        mapNames.put(gameMap1, "Forest");

        Player player = new Player("Explorer", 'ඞ', 10002
        );
        this.addPlayer(player, gameMap1.at(1, 1));

        // Give player weapons to test REQ3 mechanics
        player.addItemToInventory(new Axe());
        player.addItemToInventory(new Torch());
        player.addItemToInventory(new Bow());
        System.out.println("DEBUG: Added all weapons to player inventory for testing");

        // REQ3: Add enemies and weapons
        System.out.println("DEBUG: Setting up REQ3 weapons and enemies...");

        // Add enemies at correct positions
        gameMap1.at(0, 1).addActor(new Bear());
        System.out.println("DEBUG: Added Bear at (0,1)");

        gameMap1.at(3, 1).addActor(new Wolf());
        System.out.println("DEBUG: Added Wolf at (3,1)");

        // Add weapons as items to locations
        try {
            Axe axe = new Axe();
            gameMap1.at(4, 1).addItem(axe);
            System.out.println("DEBUG: Added Axe at (4,1)");

            Torch torch = new Torch();
            gameMap1.at(5, 1).addItem(torch);
            System.out.println("DEBUG: Added Torch at (5,1)");

            Bow bow = new Bow();
            gameMap1.at(6, 1).addItem(bow);
            System.out.println("DEBUG: Added Bow at (6,1)");

            // Check if items were actually added
            System.out.println("DEBUG: Items at (4,1): " + gameMap1.at(4,1).getItems().size());
            System.out.println("DEBUG: Items at (5,1): " + gameMap1.at(5,1).getItems().size());
            System.out.println("DEBUG: Items at (6,1): " + gameMap1.at(6,1).getItems().size());

        } catch (Exception e) {
            System.out.println("ERROR adding weapons: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("DEBUG: REQ3 setup complete!");

        // Plains map setup
        List<String> map2 = Arrays.asList(
                ".................T.......",
                "..C......................",
                ".......A..........w......",
                ".........................",
                "...................Y.....",
                ".........................",
                "..._.....................",
                "........................."
        );

        GameMap gameMap2 = new GameMap("Plains", groundCreator, map2);
        this.addGameMap(gameMap2);
        mapNames.put(gameMap2, "Plains");

        // REQ1: TELEPORTATION SETUP
        Location doorLocation1 = gameMap1.at(1,0);
        Teleportable teleDoor1 = doorLocation1.getGroundAs(Teleportable.class);
        teleDoor1.addLocation(gameMap1.at(10, 9));
        teleDoor1.addLocation(gameMap2.at(5, 5));

        Location circleLocation1 = gameMap1.at(1,2);
        Teleportable teleCircle1 = circleLocation1.getGroundAs(Teleportable.class);
        teleCircle1.addLocation(gameMap1.at(7, 7));
        teleCircle1.addLocation(gameMap2.at(0,0));

        TeleportCube teleportCube = new TeleportCube();
        teleportCube.addLocation(gameMap1.at(10, 0));
        teleportCube.addLocation(gameMap2.at(10, 0));
        player.addItemToInventory(teleportCube);

        // REQ2: ANIMAL SPAWNER INITIALIZATION
        Location locationOfTundraAtForest = gameMap1.at(2,9);
        Spawnable tundra1 = locationOfTundraAtForest.getGroundAs(Spawnable.class);
        if (tundra1 != null){
            tundra1.addCreature(new Bear());
        }

        Location locationOfCaveAtForest = gameMap1.at(7,9);
        Spawnable cave1 = locationOfCaveAtForest.getGroundAs(Spawnable.class);
        if (cave1 != null){
            cave1.addCreature(new Bear());
            cave1.addCreature(new Deer());
            cave1.addCreature(new Wolf());
        }

        Location locationOfMeadowAtForest = gameMap1.at(3,4);
        Spawnable meadow1 = locationOfMeadowAtForest.getGroundAs(Spawnable.class);
        if (meadow1 != null){
            meadow1.addCreature(new Deer());
        }

        Location locationOfTundraAtPlains = gameMap2.at(3,6);
        Spawnable tundra2 = locationOfTundraAtPlains.getGroundAs(Spawnable.class);
        if (tundra2 != null){
            tundra2.addCreature(new Wolf());
        }

        Location locationOfCaveAtPlains = gameMap2.at(2,1);
        Spawnable cave2 = locationOfCaveAtPlains.getGroundAs(Spawnable.class);
        if (cave2 != null){
            cave2.addCreature(new Bear());
            cave2.addCreature(new Wolf());
        }

        Location locationOfMeadowAtPlains = gameMap2.at(18,2);
        Spawnable meadow2 = locationOfMeadowAtPlains.getGroundAs(Spawnable.class);
        if (meadow2 != null){
            meadow2.addCreature(new Deer());
            meadow2.addCreature(new Bear());
        }
    }
}