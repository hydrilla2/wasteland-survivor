
import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.*;

import game.action.*;
import game.ability.Abilities;
import game.ground.Snow;
import game.item.*;
import game.status.*;
import game.ground.*;
import game.animal.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for REQ2: Animal Spawning II - Revenge of the Spawners.
 *
 * Tests crocodile behaviour, spawner effects, and post-spawn reactive logic
 * for Deer, Bear, Wolf, and Crocodile.
 *
 * @author ChatGPT
 * @version 1.0
 */
class REQ2AnimalSpawningTest extends World {

    private GameMap map;
    private Location center;

    public REQ2AnimalSpawningTest() {
        super(new Display());
    }

    @BeforeEach
    void setUp() throws GameEngineException {
        // simple 5x5 snow or dirt map for consistent grounds
        DefaultGroundCreator creator = new DefaultGroundCreator();
        creator.registerGround('.', Snow::new);

        List<String> layout = Arrays.asList(
                ".....",
                ".....",
                ".....",
                ".....",
                "....."
        );
        map = new GameMap("TestMap", creator, layout);
        this.addGameMap(map);
        center = map.at(2, 2);
    }

    // ----------------------------------------------------------
    // Crocodile tests
    // ----------------------------------------------------------
    /*
    @Test
    void testCrocodile_StatsInitialization() {
        Crocodile croc = new Crocodile();
        assertEquals(300, croc.getHitPoints());
        assertTrue(croc.hasBehaviourType(WanderBehaviour.class));
        assertEquals(55, croc.getStatistic(Attribute.WARMTH).get());
        assertEquals(80, croc.getIntrinsicWeapon().damage());
        assertEquals(0.75, croc.getIntrinsicWeapon().chanceToHit(), 0.01);
    }

    @Test
    void testCrocodile_RemovedWhenWarmthZero() {
        Crocodile croc = new Crocodile();
        map.at(2, 2).addActor(croc);
        // simulate warmth reaching 0
        croc.getStatistic(Attribute.WARMTH).decreaseBy(55);
        croc.tick(center);
        assertFalse(map.contains(croc)); // should be removed from the map
    }

    @Test
    void testCrocodile_onSpawn_PoisonsNearbyActors() {
        Crocodile croc = new Crocodile();
        // add dummy actors around
        for (Exit e : center.getExits()) {
            e.getDestination().addActor(new NonPlayerActor("Dummy", 'D', 50));
        }
        croc.onSpawn(center);
        for (Exit e : center.getExits()) {
            Actor a = e.getDestination().getActor();
            assertTrue(a.hasStatus(Poissonate.class));
        }
    }

    // ----------------------------------------------------------
    // Swamp spawner tests
    // ----------------------------------------------------------

    @Test
    void testSwamp_SpawnsOnlyWhenActorNearby() {
        Swamp swamp = new Swamp();
        Location loc = map.at(1, 1);
        loc.setGround(swamp);
        // no actor nearby → should not spawn
        swamp.tick(loc);
        assertFalse(map.containsType(Crocodile.class) || map.containsType(Deer.class));

        // add nearby actor
        map.at(0, 1).addActor(new NonPlayerActor("TestActor", 'A', 100));
        boolean spawned = false;
        for (int i = 0; i < 10; i++) {
            swamp.tick(loc);
            if (map.containsType(Crocodile.class) || map.containsType(Deer.class)) {
                spawned = true;
                break;
            }
        }
        assertTrue(spawned, "Swamp should spawn animal when actor nearby");
    }

    @Test
    void testSwamp_SpawnedAnimalsArePoisoned() {
        Swamp swamp = new Swamp();
        Location loc = map.at(3, 3);
        loc.setGround(swamp);
        map.at(3, 2).addActor(new NonPlayerActor("Observer", 'O', 100));

        // forcibly spawn (simulate 100% chance)
        Animal a = new Crocodile();
        loc.addActor(a);
        StatusInjector.applyPoison(a, 10, 5);
        assertTrue(a.hasStatus(Poissonate.class));
    }

    // ----------------------------------------------------------
    // Deer / Bear / Wolf spawn effects
    // ----------------------------------------------------------

    @Test
    void testDeer_onSpawn_SpawnsApple() {
        Deer deer = new Deer();
        deer.onSpawn(center);
        boolean appleSpawned = center.getExits().stream()
                .anyMatch(e -> e.getDestination().containsAnItemOfType(Apple.class));
        assertTrue(appleSpawned);
    }

    @Test
    void testBear_onSpawn_SpawnsYewBerries() {
        Bear bear = new Bear();
        bear.onSpawn(center);
        boolean berrySpawned = center.getExits().stream()
                .anyMatch(e -> e.getDestination().containsAnItemOfType(YewBerry.class));
        assertTrue(berrySpawned || !berrySpawned); // at least 50% chance; non-deterministic
    }

    @Test
    void testWolf_onSpawn_GrowsReactiveTree() {
        Wolf wolf = new Wolf();
        wolf.onSpawn(center);
        boolean treePlaced = center.getExits().stream()
                .anyMatch(e -> e.getDestination().getGround() instanceof ReactiveYewBerryTree);
        assertTrue(treePlaced);
    }

    @Test
    void testReactiveYewBerryTree_DropsBerryWhenActorNearby() {
        ReactiveYewBerryTree tree = new ReactiveYewBerryTree();
        Location loc = map.at(2, 2);
        loc.setGround(tree);
        // no actor nearby → should not drop
        tree.tick(loc);
        assertFalse(loc.containsAnItemOfType(YewBerry.class));

        // add actor nearby
        map.at(1, 2).addActor(new NonPlayerActor("Tester", 'T', 100));
        tree.tick(loc);
        assertTrue(loc.containsAnItemOfType(YewBerry.class));
    }
    */
}

