package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.*;
import game.GameFactory;
import game.animal.Animal;
import game.animal.Bear;
import game.animal.Deer;
import game.animal.Wolf;
import game.ground.*;
import game.interfaces.Spawnable;
import game.interfaces.Teleportable;
import game.plant.*;
import game.state.DestroyState;
import game.state.FireState;
import game.statefulCreature.Dragon;
import game.statefulCreature.Phoenix;
import game.statefulCreature.StatefulCreature;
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

        GameMap forest = new GameMap("Forest", groundCreator, map1);
        this.addGameMap(forest);
        mapNames.put(forest, "Forest");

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

        GameMap plains = new GameMap("Plains", groundCreator, map2);
        this.addGameMap(plains);
        mapNames.put(plains, "Plains");

        Player player = GameFactory.createPlayerWithStarterItems(forest, plains);
        this.addPlayer(player, forest.at(1, 1));

//        StatefulCreature phoenix = new Phoenix();
//        phoenix.initState(new DestroyState(phoenix));
//        forest.at(3, 2).addActor(phoenix);

        StatefulCreature dragon = new Dragon();
        forest.at(2, 3).addActor(dragon);

//        GameFactory.placeAnimals(forest);

        GameFactory.registerTeleportLocations(forest, plains);

        // REQ2: ANIMAL SPAWNER INITIALIZATION
        GameFactory.registerSpawnAnimals(forest, plains);

    }
}