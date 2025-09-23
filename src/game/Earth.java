package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.*;
import game.animal.Animal;
import game.animal.Bear;
import game.animal.Deer;
import game.animal.Wolf;
import game.ground.Snow;
import game.ground.Tundra;
import game.ground.Cave;
import game.interfaces.Spawnable;
import game.ground.Meadow;
import game.plant.HazelnutTree;
import game.plant.WildAppleTree;
import game.plant.YewBerryTree;

import java.util.Arrays;
import java.util.List;

/**
 * Represents the game world, focus on the "Earth" environment where the
 * player, animals, and plants exist.
 *
 * @author Adrian Kristanto
 * @modified Tan Ying Bin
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


        List<String> map = Arrays.asList(
                "......................T..........Y......",
                "....T.A.Y..................A............",
                "........................................",
                "..............................T.........",
                "...w.....T..............................",
                "................................A.......",
                ".............A................Y.........",
                ".....T...........Y......................",
                "..............A..........Y..............",
                ".._....C................................"
        );

        GameMap gameMap = new GameMap("Forest", groundCreator, map);
        this.addGameMap(gameMap);

        Player player = new Player("Explorer", 'ඞ', 100);
        this.addPlayer(player, gameMap.at(1, 1));

        Animal deer = new Deer();
        gameMap.at(2, 2).addActor(deer);
        Animal wolf = new Wolf();
        gameMap.at(8, 2).addActor(wolf);
        Animal bear= new Bear();
        gameMap.at(10, 2).addActor(bear);
        Animal deer2 = new Deer();
        gameMap.at(5, 3).addActor(deer2);
        Animal wolf2 = new Wolf();
        gameMap.at(18, 2).addActor(wolf2);
        Animal bear2= new Bear();
        gameMap.at(20, 5).addActor(bear2);
        Animal deer3 = new Deer();
        gameMap.at(35, 9).addActor(deer3);
        Animal wolf3 = new Wolf();
        gameMap.at(19, 8).addActor(wolf3);
        Animal bear3= new Bear();
        gameMap.at(30, 2).addActor(bear3);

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
}
