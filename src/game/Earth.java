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
import java.util.List;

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
                ".........................",
                ".........................",
                ".........................",
                ".........................",
                ".........................",
                ".........................",
                ".........................",
                "........................."
        );

        GameMap gameMap2 = new GameMap("Plains", groundCreator, map2);
        this.addGameMap(gameMap2);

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
    }

    Location locationOfTundraAtForest = gameMap.at(2,9);
    Spawnable tundra = locationOfTundraAtForest.getGroundAs(Spawnable.class);
        if (tundra != null){

        tundra.addCreature(new Bear());
    }

    Location locationOfCaveAtForest = gameMap.at(7,9);
    Spawnable cave = locationOfCaveAtForest.getGroundAs(Spawnable.class);
        if (cave != null){

        cave.addCreature(new Bear());
        cave.addCreature(new Deer());
        cave.addCreature(new Wolf());
    }


    Location locationOfMeadowAtForest = gameMap.at(3,4);
    Spawnable meadow =
            locationOfMeadowAtForest.getGroundAs(Spawnable.class);
        if (meadow != null){

        meadow.addCreature(new Deer());
    }
}
