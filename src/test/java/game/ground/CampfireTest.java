package game.ground;

import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.NumberRange;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import game.attribute.Attribute;
import game.time.TimeManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;

/**
 * Unit tests for the Campfire class.
 * Tests the campfire’s lifecycle and warmth behavior.
 *
 * Covers:
 * 1. Typical case - campfire lasts 5 turns.
 * 2. Edge case - still active before 5 turns.
 * 3. Functional case - provides warmth to nearby actors at night.
 *
 * @author FARIDA
 * @version 1.1
 */
class CampfireTest {

    private Campfire campfire;
    private Location mockLocation;
    private GameMap mockMap;

    /**
     * Sets up mock map and location before each test.
     */
    @BeforeEach
    void setUp() {
        campfire = new Campfire();
        mockLocation = mock(Location.class);
        mockMap = mock(GameMap.class);

        when(mockLocation.map()).thenReturn(mockMap);
        when(mockMap.getXRange()).thenReturn(new NumberRange(0, 10));
        when(mockMap.getYRange()).thenReturn(new NumberRange(0, 10));
        when(mockLocation.x()).thenReturn(5);
        when(mockLocation.y()).thenReturn(5);
    }

    /**
     * Typical test: verifies that the campfire burns for 5 turns
     * and then turns into ash.
     */
    @Test
    void testCampfireBurnsOutAfterFiveTurns() {
        for (int i = 0; i < 5; i++) {
            campfire.tick(mockLocation);
        }
        verify(mockLocation, times(1)).setGround(any(Ash.class));
    }

    /**
     * Edge case test: verifies that the campfire does not burn out
     * before 5 turns.
     */
    @Test
    void testCampfireStillActiveBeforeFiveTurns() {
        for (int i = 0; i < 4; i++) {
            campfire.tick(mockLocation);
        }
        verify(mockLocation, never()).setGround(any(Ash.class));
    }

    /**
     * Functional test: verifies that nearby actors gain warmth
     * when it is night and a campfire is present.
     */
    @Test
    void testCampfireProvidesWarmthAtNight() {
        // Prepare environment
        TimeManager.getInstance().reset();

        // Simulate night phase (turn > 10)
        for (int i = 0; i < 11; i++) {
            TimeManager.getInstance().advanceTurn();
        }

        // Mock nearby actor with warmth attribute
        Actor mockActor = mock(Actor.class);
        when(mockActor.hasStatistic(Attribute.WARMTH)).thenReturn(true);

        // Mock nearby location that contains the actor
        Location nearbyLocation = mock(Location.class);
        when(nearbyLocation.containsAnActor()).thenReturn(true);
        when(nearbyLocation.getActor()).thenReturn(mockActor);

        // Make getNearbyLocations() return one nearby location
        when(mockLocation.getNearbyLocations(1)).thenReturn(List.of(nearbyLocation));

        // Trigger campfire tick at night
        campfire.tick(mockLocation);

        // Verify that warmth was increased by +2
        verify(mockActor, times(1)).modifyAttribute(
                eq(Attribute.WARMTH),
                eq(ActorAttributeOperation.INCREASE),
                eq(2)
        );
    }
}
