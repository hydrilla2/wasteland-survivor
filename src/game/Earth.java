package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.*;
import game.GameFactory;
import game.animal.Animal;
import game.animal.Deer;
import game.animal.Wolf;
import game.ground.*;
import game.interfaces.Teleportable;
import game.plant.*;
import game.state.DestroyState;
import game.statefulCreature.Dragon;
import game.statefulCreature.Phoenix;
import game.statefulCreature.StatefulCreature;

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

        groundCreator.registerGround('#', TeleDoor::new);
        groundCreator.registerGround('O', TeleCircle::new);

        List<String> map1 = Arrays.asList(
                ".#....................T..........Y......",
                "....T.A.Y..................A............",
                ".O......................................",
                "..............................T.........",
                ".........T..............................",
                "................................A.......",
                ".............A................Y.........",
                ".....T...........Y......................",
                "..............A..........Y..............",
                "........................................"
        );

        GameMap forest = new GameMap("Forest", groundCreator, map1);
        this.addGameMap(forest);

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

        GameMap plains = new GameMap("Plains", groundCreator, map2);
        this.addGameMap(plains);

        Player player = GameFactory.createPlayerWithStarterItems(forest, plains);
        this.addPlayer(player, forest.at(1, 1));

//        StatefulCreature phoenix = new Phoenix();
//        phoenix.initState(new DestroyState(phoenix));
//        forest.at(3, 2).addActor(phoenix);

//        StatefulCreature dragon = new Dragon();
//        forest.at(2, 3).addActor(dragon);

        Wolf wolf = new Wolf();
        forest.at(2,2).addActor(wolf);
//        GameFactory.placeAnimals(forest);

        GameFactory.registerTeleportLocations(forest, plains);
    }

}
