package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.*;
import game.ground.*;
import game.plant.*;
import game.statefulCreature.Phoenix;
import game.statefulCreature.StatefulCreature;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Earth extends World {

    private static final Map<GameMap, String> mapNames = new HashMap<>();

    public Earth(Display display) {
        super(display);
    }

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
        groundCreator.registerGround('✦', Campfire::new);
        groundCreator.registerGround('░', Ash::new);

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
                ".#...............T.......",
                "..C......................",
                ".O.....A..........w......",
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
//        forest.at(3, 2).addActor(phoenix);

        GameFactory.registerTeleportLocations(forest, plains);
        GameFactory.registerSpawnAnimals(forest, plains);

        // Place campfire for testing - at position (4, 4) - middle of map
        forest.at(4, 4).setGround(new Campfire());
    }

    @Override
    protected void gameLoop() throws edu.monash.fit2099.engine.GameEngineException {
        game.time.TimeManager.getInstance().advanceTurn();
        super.gameLoop();
    }
}