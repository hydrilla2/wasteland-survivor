package game.time;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the TimeManager class.
 * Verifies turn counting, day/night switching, and reset behavior.
 *
 * @author FARIDA
 */
class TimeManagerTest {

    private TimeManager timeManager;

    /**
     * Sets up a fresh TimeManager instance before each test.
     */
    @BeforeEach
    void setUp() {
        timeManager = TimeManager.getInstance();
        timeManager.reset();
    }

    /**
     * Test that the turn counter increases correctly after each advanceTurn() call.
     */
    @Test
    void testTurnCounterIncrements() {
        assertEquals(0, timeManager.getTurnCount());
        timeManager.advanceTurn();
        timeManager.advanceTurn();
        assertEquals(2, timeManager.getTurnCount());
    }

    /**
     * Test that the TimeManager switches from day to night every 10 turns.
     */
    @Test
    void testDayNightCycleSwitch() {
        // First 10 turns → Day
        for (int i = 0; i < 10; i++) {
            timeManager.advanceTurn();
        }
        assertTrue(timeManager.isNight(), "Should still be day at turn 10");

        // Next turn → Night
        timeManager.advanceTurn();
        assertTrue(timeManager.isNight(), "Should switch to night at turn 11");

        // After 20 turns → Back to day
        for (int i = 0; i < 9; i++) {
            timeManager.advanceTurn();
        }
        assertFalse(timeManager.isNight(), "Should return to day at turn 21");
    }

    /**
     * Test that reset() correctly clears the turn count and registered objects.
     */
    @Test
    void testResetFunctionality() {
        timeManager.advanceTurn();
        timeManager.advanceTurn();
        assertEquals(2, timeManager.getTurnCount());

        timeManager.reset();
        assertEquals(0, timeManager.getTurnCount());
        assertEquals(1, timeManager.getTurnInPhase());
    }
}
