package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.animal.Animal;
import game.animal.Bear;
import game.animal.Deer;
import game.animal.Wolf;
import game.ground.Snow;
import game.plant.HazelnutTree;
import game.plant.WildAppleTree;
import game.plant.YewBerryTree;

import java.util.Arrays;
import java.util.List;

public class Earth extends World {
    public Earth(Display display) {
        super(display);
    }

    public void constructWorld() throws Exception {
        DefaultGroundCreator groundCreator = new DefaultGroundCreator();
        groundCreator.registerGround('.', Snow::new);
        groundCreator.registerGround('T', WildAppleTree::new);
        groundCreator.registerGround('A', HazelnutTree::new);
        groundCreator.registerGround('Y', YewBerryTree::new);

        List<String> map = Arrays.asList(
                "........................................",
                "....T.A.Y...............................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................"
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
    }
}
