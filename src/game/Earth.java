package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.*;
import game.GameFactory;
import game.animal.Bear;
import game.animal.Deer;
import game.animal.Wolf;
import game.ground.*;
import game.interfaces.Spawnable;
import game.interfaces.Teleportable;
import game.plant.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the game world, focus on the "Earth" environment where the
 * player, animals, and plants exist.
 *
 * @author Adrian Kristanto
 * @modified Tan Ying Bin, Tan Le Han
 * @version 1.0
 * @since 2025-09-10
 */
public class Earth extends World {

    private static final Map<GameMap, String> mapNames = new HashMap<>();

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

        // GameFactory.placeAnimals(forest);

        GameFactory.registerTeleportLocations(forest, plains);

        //Initialize Animal for each spawnable place in Forest
        Location locationOfTundraAtForest = forest.at(2,9);
        Spawnable tundra1 =
            locationOfTundraAtForest.getGroundAs(Spawnable.class);

        if (tundra1 != null){
            tundra1.addCreature(new Bear());
        }

        Location locationOfCaveAtForest = forest.at(7,9);
        Spawnable cave1 = locationOfCaveAtForest.getGroundAs(Spawnable.class);

        if (cave1 != null){
            cave1.addCreature(new Bear());
            cave1.addCreature(new Deer());
            cave1.addCreature(new Wolf());
        }

        Location locationOfMeadowAtForest = forest.at(3,4);
        Spawnable meadow1 =
            locationOfMeadowAtForest.getGroundAs(Spawnable.class);

        if (meadow1 != null){
            meadow1.addCreature(new Deer());
        }

        //Initialize Animal for each spawnable place in Plains
        Location locationOfTundraAtPlains = plains.at(3,6);
        Spawnable tundra2 =
                locationOfTundraAtPlains.getGroundAs(Spawnable.class);

        if (tundra2 != null){
            tundra2.addCreature(new Wolf());
        }

        Location locationOfCaveAtPlains = plains.at(2,1);
        Spawnable cave2 = locationOfCaveAtPlains.getGroundAs(Spawnable.class);

        if (cave2 != null){
            cave2.addCreature(new Bear());
            cave2.addCreature(new Wolf());
        }

        Location locationOfMeadowAtPlains = plains.at(18,2);
        Spawnable meadow2 =
                locationOfMeadowAtPlains.getGroundAs(Spawnable.class);

        if (meadow2 != null){
            meadow2.addCreature(new Deer());
            meadow2.addCreature(new Bear());
        }
    }
}
