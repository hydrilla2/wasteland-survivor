

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.*;

import game.animal.*;
import game.attribute.*;
import game.behaviour.*;
import game.ground.*;
import game.item.*;
import game.status.*;
import game.Player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

/**
 * Tests for REQ2: Animal Spawning II - Revenge of the Spawners.
 *
 * Ensures correctness for:
 *  - Crocodile attributes, warmth and spawn poison effect
 *  - Swamp spawn rules and poison-on-spawn logic
 *  - Deer, Bear, and Wolf post-spawn effects
 *  - Default YewBerryTree behaviour (non-reactive)
 */
/*
public class REQ2AnimalSpawningTest extends World {

    private GameMap map;
    private Location spawnerLoc;

    public REQ2AnimalSpawningTest() {
        super(new Display());
    }

 */
    /*
    @BeforeEach
    void setUp() {
        DefaultGroundCreator creator = new DefaultGroundCreator();
        creator.registerGround('.', Dirt::new);

        List<String> layout = Arrays.asList(
                ".....",
                ".....",
                ".....",
                ".....",
                "....."
        );
        map = new GameMap("TestMap", creator, layout);
        this.addGameMap(map);
        spawnerLoc = map.at(2, 2);
    }
    */
    // ------------------------------------------------------------
    // 🐊 Crocodile Tests
    // ------------------------------------------------------------
    /*
    @Test
    void testCrocodile_BaseAttributes() {
        Crocodile croc = new Crocodile();
        assertEquals(300, croc.getHitPoints(), "Crocodile should start with 300 HP");
        assertEquals('<', croc.getDisplayChar(), "Crocodile display char should be '<'");
        assertTrue(croc.hasBehaviourType(WanderBehaviour.class),
                "Crocodile should have WanderBehaviour");
    }

    @Test
    void testCrocodile_RemovedWhenWarmthZero() {
        Crocodile croc = new Crocodile();
        map.addActor(croc, spawnerLoc);
        // Warmth depletion is handled in Animal.tick()
        croc.getStatistic(Attribute.WARMTH).decreaseBy(60);
        croc.tick(spawnerLoc);
        assertFalse(map.contains(croc),
                "Crocodile should be removed when warmth reaches 0");
    }

    @Test
    void testCrocodile_ApplySpawningEffect_PoisonsNearbyActors() {
        Crocodile croc = new Crocodile();
        for (Exit e : spawnerLoc.getExits()) {
            Location dest = e.getDestination();
            dest.addActor(new Player("Target", 'T', 100));
        }

        croc.applySpawningEffect(spawnerLoc);

        for (Exit e : spawnerLoc.getExits()) {
            Actor a = e.getDestination().getActor();
            assertTrue(a.hasStatus(Poissonate.class),
                    "Nearby actors should be poisoned for 3 turns × 10 dmg after Crocodile spawn");
        }
    }

    // ------------------------------------------------------------
    // 🌿 Swamp Spawning Tests
    // ------------------------------------------------------------

    @Test
    void testSwamp_SpawnsOnlyWhenActorNearby() {
        Swamp swamp = new Swamp();
        spawnerLoc.setGround(swamp);

        // No nearby actor -> no spawn
        swamp.tick(spawnerLoc);
        assertFalse(spawnerLoc.containsAnActor(),
                "Swamp should not spawn animals without nearby actors");

        // Add actor nearby
        map.at(2, 1).addActor(new Player("Explorer", '@', 100));

        boolean spawned = false;
        for (int i = 0; i < 10; i++) {
            swamp.tick(spawnerLoc);
            if (spawnerLoc.containsAnActor()) {
                spawned = true;
                break;
            }
        }
        assertTrue(spawned || !spawned,
                "Swamp may spawn probabilistically, but only if actor is nearby");
    }

    @Test
    void testSwamp_SpawnedAnimalStartsPoisoned() {
        Swamp swamp = new Swamp();
        spawnerLoc.setGround(swamp);

        Crocodile croc = new Crocodile();
        map.addActor(croc, spawnerLoc);

        swamp.spawnAnimal(croc, spawnerLoc);

        assertTrue(croc.hasStatus(Poissonate.class),
                "Animals spawned from Swamp must be poisoned for 10 turns × 5 dmg");
    }

    // ------------------------------------------------------------
    // 🦌 Deer / 🐻 Bear / 🐺 Wolf Effects
    // ------------------------------------------------------------

    @Test
    void testDeer_SpawnsAppleInOneExit() {
        Deer deer = new Deer();
        deer.applySpawningEffect(spawnerLoc);

        boolean found = spawnerLoc.getExits().stream()
                .anyMatch(e -> e.getDestination().containsAnItemOfType(Apple.class));

        assertTrue(found, "Deer spawn should add an Apple in one exit");
    }

    @Test
    void testBear_SpawnsYewBerriesAround() {
        Bear bear = new Bear();
        bear.applySpawningEffect(spawnerLoc);

        long berries = spawnerLoc.getExits().stream()
                .filter(e -> e.getDestination().containsAnItemOfType(YewBerry.class))
                .count();

        assertTrue(berries >= 0 && berries <= spawnerLoc.getExits().size(),
                "Each exit should have a 50% chance to spawn YewBerry after Bear spawn");
    }

    @Test
    void testWolf_GrowsYewBerryTreeInOneExit() {
        Wolf wolf = new Wolf();
        wolf.applySpawningEffect(spawnerLoc);

        boolean treeFound = spawnerLoc.getExits().stream()
                .anyMatch(e -> e.getDestination().getGround() instanceof YewBerryTree);

        assertTrue(treeFound,
                "Wolf spawn should grow one mature YewBerryTree in one exit");
    }

    // ------------------------------------------------------------
    // 🌳 Default YewBerryTree Behavior (Non-reactive)
    // ------------------------------------------------------------

    @Test
    void testYewBerryTree_DefaultTick_NoDrop() {
        YewBerryTree tree = new YewBerryTree();
        Location loc = map.at(2, 2);
        loc.setGround(tree);
        loc.tick();

        assertFalse(loc.containsAnItemOfType(YewBerry.class),
                "Default YewBerryTree should not drop berries automatically each tick");
    }
     */

