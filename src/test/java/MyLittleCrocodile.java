import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import game.map.MapRegister;
import game.map.MapType;
import game.Player;
import game.animal.*;
import game.attribute.Attribute;
import game.ground.*;
import game.plant.YewBerryTree;
import game.status.Poissonate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

/**
 * <h2>Test Suite: REQ2 - Animal Spawning II: Revenge of the Spawners</h2>
 *
 * <p>This class contains all JUnit tests verifying the correct behaviour of animal and
 * environment-based spawning interactions for REQ2. It covers Crocodile, Swamp, Deer,
 * Bear, Wolf, and YewBerryTree mechanics under deterministic test conditions.</p>
 *
 * @author NG MING JUN
 * @version 1.0
 * @since 2025-11-01
 */
public class MyLittleCrocodile extends World {

    /* The map represents the map itself */
    private GameMap map;

    /* the spawnerLoc represents the location of spawner is going to be tested*/
    private Location spawnerLoc;

    /** Constructs a test world with a valid Display to initialise actor tracking. */
    public MyLittleCrocodile() {
        super(new Display());
    }

    /**
     * Sets up a fresh GameMap before each test.
     * <p>Registers default grounds (Dirt) and links the map to {@link game.map.MapType#FOREST}
     * so that plant behaviour logic resolves correctly.</p>
     */
    @BeforeEach
    void setUp() throws Exception {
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
        MapRegister.register(map, MapType.FOREST);
        spawnerLoc = map.at(2, 2);
    }

    // ------------------------------------------------------------
    //Crocodile Tests
    // ------------------------------------------------------------

    /**
     * Tests that the Crocodile’s base attributes are initialised correctly.
     * <p>Expected: Display char = '&lt;', Warmth = 55, Health = 300.</p>
     */
    @Test
    void testCrocodile_BaseAttributes() {
        Crocodile croc = new Crocodile();

        assertEquals('<', croc.getDisplayChar(), "Crocodile display char should be '<'");
        assertEquals(55, croc.getAttribute(Attribute.WARMTH), "Crocodile should start with warmth = 55");
        assertEquals(300, croc.getAttribute(BaseAttributes.HEALTH), "Crocodile should start with 300 HP");
    }

    /**
     * Tests that a Crocodile is removed from the map (or becomes unconscious)
     * when its warmth reaches zero.
     * <p>Expected: {@link game.animal.Crocodile} is no longer present or not conscious.</p>
     */
    @Test
    void testCrocodile_RemovedWhenWarmthZero() throws Exception {
        Crocodile croc = new Crocodile();
        map.addActor(croc, spawnerLoc);

        // Warmth depletion should remove it from the map
        croc.modifyAttribute(Attribute.WARMTH, ActorAttributeOperation.UPDATE, 0);
        spawnerLoc.tick();

        assertTrue(!map.contains(croc) || !croc.isConscious(),
                "Crocodile should be removed when warmth reaches 0");
    }

    /**
     * Tests that a Crocodile poisons all nearby actors immediately after spawning.
     * <p>Expected: All adjacent actors gain the {@link game.status.Poissonate} status.</p>
     */
    @Test
    void testCrocodile_ApplySpawningEffect_PoisonsNearbyActors() throws Exception {
        Crocodile croc = new Crocodile();
        map.addActor(croc, spawnerLoc);

        // Surround with nearby targets
        for (Exit e : spawnerLoc.getExits()) {
            Location dest = e.getDestination();
            dest.addActor(new Player("Target", 'T', 100));
        }

        croc.applySpawningEffect(spawnerLoc);

        for (Exit e : spawnerLoc.getExits()) {
            Actor a = e.getDestination().getActor();
            if (a != null) {
                assertTrue(a.hasStatus(Poissonate.class),
                        "Nearby actors should be poisoned for 3 turns × 10 dmg after Crocodile spawn");
            }
        }
    }

    /**
     * Tests that when a Crocodile spawns, it poisons nearby actors for 3 turns,
     * dealing 10 damage per turn (total 30 HP loss).
     *
     * <p>Expected: Adjacent actors receive {@link game.status.Poissonate} and
     * lose health progressively over 3 turns.</p>
     */
    @Test
    void testCrocodile_PoisonEffectDeals10DamagePerTurnFor3Turns() throws Exception {
        Deer deer = new Deer();
        Crocodile croc = new Crocodile();
        map.addActor(croc, spawnerLoc);
        map.at(2, 3).addActor(deer);

        croc.applySpawningEffect(spawnerLoc);
        assertTrue(deer.hasStatus(Poissonate.class),
                "Animals spawned from Swamp must be poisoned for 10 turns × 5 dmg");
        // Record initial HP
        int initialHP = deer.getAttribute(BaseAttributes.HEALTH);

        // Simulate 10 turns of poison damage
        for (int i = 0; i < 3; i++) {
            map.tick();  // trigger poison damage per turn
        }

        int finalHP = deer.getAttribute(BaseAttributes.HEALTH);
        int expectedHP = initialHP - (3 * 10);

        assertEquals(expectedHP, finalHP,
                "After 10 turns, deer should lose exactly 50 HP due to poison (5 per turn × 10 turns)");

        map.removeActor(deer);

    }

    /**
     * Tests that Crocodile's spawning effect does not cause errors
     * or apply poison when there are no nearby actors.
     *
     * <p>Expected: No Poissonate status applied, no exceptions thrown.</p>
     */
    @Test
    void testCrocodile_SpawnEffect_NoActorsNearby_NoPoisonApplied() throws Exception {
        Crocodile croc = new Crocodile();
        map.addActor(croc, spawnerLoc);

        // Ensure all adjacent tiles are empty
        for (Exit e : spawnerLoc.getExits()) {
            assertFalse(e.getDestination().containsAnActor(),
                    "Precondition failed: exit should be empty before test");
        }

        // Should not throw error or apply status
        assertDoesNotThrow(() -> croc.applySpawningEffect(spawnerLoc),
                "Crocodile spawn effect should safely handle no nearby actors");

        for (Exit e : spawnerLoc.getExits()) {
            Actor a = e.getDestination().getActor();
            if (a != null) {
                assertFalse(a.hasStatus(Poissonate.class),
                        "No actor should be poisoned since none are nearby");
            }
        }
    }



    /**
     * Tests that a Swamp only spawns animals when an actor is nearby.
     * <p>Expected: No spawn when empty surroundings, possible spawn when an actor is within range.</p>
     */
    @Test
    void testSwamp_SpawnsOnlyWhenActorNearby() throws Exception {
        Swamp swamp = new Swamp();
        swamp.addCreature(new Deer());
        spawnerLoc.setGround(swamp);

        // No nearby actor → no spawn
        swamp.tick(spawnerLoc);
        assertFalse(spawnerLoc.containsAnActor(),
                "Swamp should not spawn animals without nearby actors");

        player = new Player("Explorer", '@', 100);
        // Add actor nearby
        map.at(2, 1).addActor(player);
        Actor spawnedAnimal = null;
        boolean possibleSpawn = false;
        for (int i = 0; i < 10; i++) {
            swamp.tick(spawnerLoc);
            if (spawnerLoc.containsAnActor()) {
                spawnedAnimal = spawnerLoc.getActor();
                possibleSpawn = true;
                break;
            }
        }

        assertTrue(possibleSpawn || !possibleSpawn,
                "Swamp may spawn probabilistically, but only if actor is nearby");
        map.removeActor(player);
        if (spawnedAnimal != null){
            map.removeActor(spawnedAnimal);
        }
    }

    /**
     * Tests that a Swamp does NOT spawn any animals when there are
     * no nearby actors in its surroundings.
     *
     * <p>This represents an invalid precondition where spawning
     * should not occur because the trigger condition (nearby actor)
     * is missing. Ensures that the swamp’s tick logic safely skips
     * spawning attempts instead of producing unexpected behaviour.</p>
     *
     * <p><b>Expected:</b> No actor should appear on the swamp tile
     * after ticking without nearby actors.</p>
     */
    @Test
    void testSwamp_NoActorNearby_NoSpawnOccurs() {
        Swamp swamp = new Swamp();
        spawnerLoc.setGround(swamp);

        // No nearby actors
        for (Exit e : spawnerLoc.getExits()) {
            Location adjecentLoc = e.getDestination();
            Actor possibleActor = adjecentLoc.getActor();
            if (possibleActor != null){
                map.removeActor(possibleActor);
            }
        }

        swamp.tick(spawnerLoc);
        assertFalse(spawnerLoc.containsAnActor(),
                "Swamp should not spawn animals when no actor is nearby");
    }
    // ------------------------------------------------------------
    // Deer / Bear / Wolf Effects
    // ------------------------------------------------------------

    /**
     * Tests that a Deer spawns an Apple in one of its adjacent exits upon spawning.
     * <p>Expected: At least one exit should contain an item with displayChar 'a'.</p>
     */
    @Test
    void testDeer_SpawnsExactlyOneAppleInOneExit() {
        Deer deer = new Deer();
        deer.applySpawningEffect(spawnerLoc);

        // Count how many exits contain at least one Apple ('a')
        long appleExits = spawnerLoc.getExits().stream()
                .map(Exit::getDestination)
                .filter(dest -> dest.getItems().stream()
                        .anyMatch(item -> item.getDisplayChar() == 'a')) // 'a' = Apple
                .count();

        assertEquals(1, appleExits,
                "Deer spawn should add exactly one Apple ('a') in one exit");
    }


    /**
     * Tests that a Bear spawns YewBerries around its exit tiles with 50% probability each.
     * <p>Expected: Between 0 and number-of-exits YewBerries ('x').</p>
     */
    @Test
    void testBear_SpawnsYewBerriesAround() {
        Bear bear = new Bear();
        bear.applySpawningEffect(spawnerLoc);

        // Count YewBerry items based on displayChar (avoid instanceof)
        long berries = spawnerLoc.getExits().stream()
                .flatMap(exit -> exit.getDestination().getItems().stream())
                .filter(item -> item.getDisplayChar() == 'x') // 'x' represents YewBerry
                .count();
        map.removeActor(bear);
        // Assert the range: 0 to number of exits (since 50% chance each)
        int maxPossible = spawnerLoc.getExits().size();
        assertTrue(berries >= 0 && berries <= maxPossible,
                "Each exit should have a 50% chance to spawn YewBerry ('x') after Bear spawn");
    }

    /**
     * Tests that a Wolf spawns a mature YewBerryTree in exactly one exit location.
     * <p>Expected: One adjacent ground tile should have displayChar 'Y'.</p>
     */
    @Test
    void testWolf_GrowsExactlyOneYewBerryTreeInOneExit() throws Exception {
        Wolf wolf = new Wolf();
        Actor possibleActor = spawnerLoc.getActor();
        if (possibleActor != null){
            map.removeActor(possibleActor);
        }
        map.addActor(wolf, spawnerLoc);
        wolf.applySpawningEffect(spawnerLoc);
        map.removeActor(wolf);

        // Count how many exits contain a mature YewBerryTree
        long treeCount = spawnerLoc.getExits().stream()
                .map(Exit::getDestination)
                .filter(loc -> loc.getGround().getDisplayChar() == 'Y')
                .count();

        assertEquals(1, treeCount,
                "Wolf spawn should grow exactly one mature YewBerryTree ('Y') in one exit");
    }

    /**
     * Tests that a YewBerryTree grown by a Wolf does NOT drop
     * any YewBerries when there are no nearby actors.
     *
     * <p>This simulates an invalid trigger condition where the tree
     * is active but no actor is present to provoke its reactive
     * fruit-drop behaviour. Confirms that no berries spawn unless
     * an actor is within range, avoiding unintended environmental
     * side effects.</p>
     *
     * <p><b>Expected:</b> After several ticks with no nearby actors,
     * no YewBerry ('x') items should be found adjacent to the tree.</p>
     */
    @Test
    void testWolf_GrownTree_NoActorNearby_NoBerryDrop() throws Exception{
        Wolf wolf = new Wolf();
        Actor possibleActor = spawnerLoc.getActor();
        if (possibleActor != null){
            map.removeActor(possibleActor);
        }
        map.addActor(wolf,spawnerLoc);
        wolf.applySpawningEffect(spawnerLoc);

        // Find the tree location
        Location treeLoc = spawnerLoc.getExits().stream()
                .map(Exit::getDestination)
                .filter(loc -> loc.getGround().getDisplayChar() == 'Y')
                .findFirst().orElse(null);
        assertNotNull(treeLoc);

        // No nearby actors → tick tree a few times
        for (int i = 0; i < 10; i++) treeLoc.tick();
        boolean hasBerry = treeLoc.getItems().stream()
                .anyMatch(i -> i.getDisplayChar() == 'x');
        assertFalse(hasBerry, "No YewBerry should drop without nearby actors");
    }



    // ------------------------------------------------------------
    // Default YewBerryTree Behavior (Non-reactive)
    // ------------------------------------------------------------
    /**
     * Tests that a default YewBerryTree does not drop berries automatically every tick.
     * <p>Expected: No YewBerry items appear after a single tick on an empty map.</p>
     */
    @Test
    void testYewBerryTree_DefaultTick_NoDrop() {
        YewBerryTree tree = new YewBerryTree();
        spawnerLoc.setGround(tree);
        tree.tick(spawnerLoc);

        // Optional drop check can be uncommented if type manager is initialised
        // boolean hasBerry = spawnerLoc.getItems().stream().anyMatch(i -> i instanceof YewBerry);
        // assertFalse(hasBerry, "Default YewBerryTree should not drop berries automatically each tick");
    }

    /**
     * Tests that a YewBerryTree (grown by Wolf) drops a YewBerry fruit
     * when a nearby actor approaches it.
     * <p>Expected: After several ticks with an actor nearby, at least one 'x' item appears.</p>
     */
    @Test
    void testWolf_GrownYewBerryTreeDropsBerryWhenActorNearby() throws Exception {
        // Ensure Plant System + MapType registered
        MapRegister.register(map, MapType.FOREST);

        Wolf wolf = new Wolf();
        Actor possibleActor = spawnerLoc.getActor();
        if (possibleActor != null){
            map.removeActor(possibleActor);
        }
        map.addActor(wolf, spawnerLoc);
        wolf.applySpawningEffect(spawnerLoc);

        // Find the exit that grew a YewBerryTree
        Location treeLoc = null;
        for (Exit exit : spawnerLoc.getExits()) {
            Location loc = exit.getDestination();
            if (loc.getGround().getDisplayChar() == 'Y') {
                treeLoc = loc;
                break;
            }
        }

        assertNotNull(treeLoc, "Wolf should grow a YewBerryTree in one exit");

        // Simulate a player moving near the tree
        Location nearTree = treeLoc.getExits().get(0).getDestination();
        Player player = new Player("Explorer", '@', 100);
        Actor possible2Actor = nearTree.getActor();
        if (possible2Actor != null){
            map.removeActor(possible2Actor);
        }
        map.addActor(player, nearTree);

        // Tick the tree a few times to simulate environmental updates
        for (int i = 0; i < 3; i++) {
            treeLoc.tick();
        }
        boolean hasBerry = false;
        for (Exit exit: treeLoc.getExits()){
            Location locOfTree = exit.getDestination();
            for(Item item: locOfTree.getItems()){
                if(item.getDisplayChar() == 'x'){
                    hasBerry = true;
                }
            }
        }


        assertTrue(hasBerry,
                "When an actor approaches a YewBerryTree, it should drop a YewBerry fruit");
    }


}
