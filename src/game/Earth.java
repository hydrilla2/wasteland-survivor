package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.*;
import game.animal.*;
import game.ground.*;
import game.interfaces.Spawnable;
import game.interfaces.Teleportable;
import game.item.TeleportCube;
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

        GameMap gameMap1 = new GameMap("Forest", groundCreator, map1);
        this.addGameMap(gameMap1);
        mapNames.put(gameMap1, "Forest");

        Player player = new Player("Explorer", 'ඞ', 100);
        this.addPlayer(player, gameMap1.at(1, 1));


//        Animal deer = new Deer();
//        gameMap1.at(2, 2).addActor(deer);
//        Animal wolf = new Wolf();
//        gameMap1.at(8, 2).addActor(wolf);
//        Animal bear= new Bear();
//        gameMap1.at(10, 2).addActor(bear);
//        Animal deer2 = new Deer();
//        gameMap1.at(5, 3).addActor(deer2);
//        Animal wolf2 = new Wolf();
//        gameMap1.at(18, 2).addActor(wolf2);
//        Animal bear2= new Bear();
//        gameMap1.at(20, 5).addActor(bear2);
//        Animal deer3 = new Deer();
//        gameMap1.at(35, 9).addActor(deer3);
//        Animal wolf3 = new Wolf();
//        gameMap1.at(19, 8).addActor(wolf3);
//        Animal bear3= new Bear();
//        gameMap1.at(30, 2).addActor(bear3);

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

        //Initialize Animal for each spawnable place in Forest
        Location locationOfTundraAtForest = gameMap1.at(2,9);
        Spawnable tundra1 =
                locationOfTundraAtForest.getGroundAs(Spawnable.class);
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
        Spawnable meadow1 =
                locationOfMeadowAtForest.getGroundAs(Spawnable.class);
        if (meadow1 != null){
            meadow1.addCreature(new Deer());
        }

        //Initialize Animal for each spawnable place in Plains
        Location locationOfTundraAtPlains = gameMap2.at(3,6);
        Spawnable tundra2 =
                locationOfTundraAtPlains.getGroundAs(Spawnable.class);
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
        Spawnable meadow2 =
                locationOfMeadowAtPlains.getGroundAs(Spawnable.class);
        if (meadow2 != null){
            meadow2.addCreature(new Deer());
            meadow2.addCreature(new Bear());
        }
    }
}
