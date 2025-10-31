package game.test;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import game.ground.Snow;
import game.map.MapRegister;
import game.map.MapType;
import game.plant.WildAppleSprout;
import game.plant.YewBerrySapling;

import java.util.Arrays;
import java.util.List;

/**
 * Unit tests for the growth and fruit production behavior of Wild Apple Sprouts
 * in different map types (Forest and Plains).
 *
 * The tests simulate ticking of plants overturns and check either the display character
 * for growth stage or the presence of apples ('a') in nearby locations.
 *
 * @author Tan Ying Bin
 *
 */
public class WildAppleSproutTest {

    private GameMap forestMap;
    private GameMap plainsMap;
    private GameMap plainsMap2;
    private Location wildAppleSproutForestLocation;
    private Location wildAppleSproutPlainsLocation;
    private Location wildAppleSproutPlainsLocation2;

    /**
     * Sets up three game maps for testing:
     *
     * Forest map with a Wild Apple Sprout at (0,0)
     * Plains map with a Wild Apple Sprout at (0,0)
     * Second Plains map for apple production test at (0,0)
     *
     * Registers the maps with the MapRegister.
     *
     * @throws GameEngineException if map creation fails
     */
    @BeforeEach
    void setUp() throws GameEngineException{
        DefaultGroundCreator groundCreator = new DefaultGroundCreator();
        groundCreator.registerGround('.', Snow::new);
        groundCreator.registerGround(',', WildAppleSprout::new);
        groundCreator.registerGround('b', YewBerrySapling::new);

        List<String> map1 = Arrays.asList(
                ",.......................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................"
        );

        forestMap = new GameMap("Forest", groundCreator, map1);
        wildAppleSproutForestLocation = forestMap.at(0,0);

        List<String> map2 = Arrays.asList(
                ",........................",
                ".........................",
                ".........................",
                ".........................",
                ".........................",
                ".........................",
                ".........................",
                "........................."
        );

        plainsMap = new GameMap("Plains", groundCreator, map2);
        wildAppleSproutPlainsLocation = plainsMap.at(0,0);

        List<String> map3 = Arrays.asList(
                ",........................",
                ".........................",
                ".........................",
                ".........................",
                ".........................",
                ".........................",
                ".........................",
                "........................."
        );

        plainsMap2 = new GameMap("Plains", groundCreator, map3);
        wildAppleSproutPlainsLocation2 = plainsMap2.at(0,0);

        MapRegister.register(forestMap, MapType.FOREST);
        MapRegister.register(plainsMap,MapType.PLAINS);
        MapRegister.register(plainsMap2,MapType.PLAINS);
    }

    /**
     * Tests that Wild Apple Sprouts in Plains skip the Sapling stage
     * and directly grow into a Tree ('T') after 3 ticks.
     */
    @Test
    void testWildAppleSproutSkipSaplingInPlains() {

        for (int i = 0; i < 4; i++) {
            wildAppleSproutPlainsLocation.getGround().tick(wildAppleSproutPlainsLocation);
            if (i < 3) {
                assertNotEquals('T', wildAppleSproutPlainsLocation.getGround().getDisplayChar(),
                        "Should not yet grow into Tree before 3 turns");
            }
        }

        assertEquals('T', wildAppleSproutPlainsLocation.getGround().getDisplayChar(),
                "Wild Apple Sprout should grow directly into Tree in Plains after 3 turns");
    }

    /**
     * Tests that Wild Apple Sprouts in Forest grow to a Sapling ('t') after 3 ticks,
     * following the normal growth progression.
     */
    @Test
    void testWildAppleGrowToTreeInForest() {

        for (int i = 0; i < 4; i++) {
            wildAppleSproutForestLocation.getGround().tick(wildAppleSproutForestLocation);
            if (i < 3) {
                assertNotEquals('T', wildAppleSproutForestLocation.getGround().getDisplayChar(),
                        "Should not yet grow into Sapling before 3 turns");
            }
        }

        assertEquals('t', wildAppleSproutForestLocation.getGround().getDisplayChar(),
                "Wild Apple Sprout should grow into Sapling in Forest after 3 turns");
    }

    /**
     * Tests that a Wild Apple Sprout in Plains produces apples ('a') in nearby locations
     * correctly over consecutive turns. Specifically, after the first turn, there should be 1 apple,
     * and after the second turn, there should be 2 apples.
     */
    @Test
    void testWildAppleSproutProduceAppleInPlains() {

        List<Location> nearby = wildAppleSproutPlainsLocation2.getNearbyLocations(1);


        wildAppleSproutPlainsLocation2.getGround().tick(wildAppleSproutPlainsLocation2);
        int appleCountAfter1 = 0;
        for (Location loc : nearby) {
            for (Item item : loc.getItems()) {  // getItems() returns all items
                if (item.getDisplayChar() == 'a') {
                    appleCountAfter1++;
                }
            }
        }
        assertEquals(1, appleCountAfter1, "After 1 turn, there should be exactly 1 Apple in nearby locations.");


        wildAppleSproutPlainsLocation2.getGround().tick(wildAppleSproutPlainsLocation2);
        int appleCountAfter2 = 0;
        for (Location loc : nearby) {
            for (Item item : loc.getItems()) {  // getItems() returns all items
                if (item.getDisplayChar() == 'a') {
                    appleCountAfter2++;
                }
            }
        }
        assertEquals(2, appleCountAfter2, "After 2 turns, there should be exactly 2 Apples in nearby locations.");
    }

}
