package game.action;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import game.attribute.Attribute;
import game.interfaces.Sleepable;
import game.time.TimeManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for the SleepAction class.
 *
 * @author FARIDA
 */
public class SleepActionTest {

    private Actor actor;
    private GameMap map;
    private Sleepable sleepable;
    private SleepAction sleepAction;

    @BeforeEach
    void setUp() {
        actor = mock(Actor.class);
        map = mock(GameMap.class);
        sleepable = mock(Sleepable.class);
        sleepAction = new SleepAction(sleepable);
        TimeManager.getInstance().reset();
    }

    /**
     * Test that the actor cannot sleep during daytime.
     */
    @Test
    void testSleepNotAllowedDuringDay() {
        assertFalse(TimeManager.getInstance().isNight());
        String result = sleepAction.execute(actor, map);
        assertTrue(result.contains("can only sleep at night"));
        verify(actor, never()).heal(anyInt());
    }

    /**
     * Test that sleeping at night restores stats after completing 3 turns.
     */
    @Test
    void testSleepRestoresStatsAtNight() {
        // Move to night
        while (!TimeManager.getInstance().isNight()) {
            TimeManager.getInstance().advanceTurn();
        }

        // Simulate: first turn (still sleeping), second turn (finished)
        when(sleepable.sleepBy(any())).thenReturn("Actor sleeps");
        when(sleepable.getSleepTime()).thenReturn(1, 0);

        // First execute → sleeping
        sleepAction.execute(actor, map);

        // Second execute → restoration triggered
        String result = sleepAction.execute(actor, map);

        verify(actor).heal(50);
        verify(actor).modifyAttribute(Attribute.HYDRATION, ActorAttributeOperation.INCREASE, 10);
        verify(actor).modifyAttribute(Attribute.WARMTH, ActorAttributeOperation.INCREASE, 10);
        assertTrue(result.contains("wakes up refreshed"));
    }

    /**
     * Test that menu description displays correct remaining sleep turns.
     */
    @Test
    void testMenuDescriptionShowsSleepTurns() {
        when(sleepable.getSleepTime()).thenReturn(3);
        String desc = sleepAction.menuDescription(actor);
        assertEquals("Sleep 3 turns", desc);
    }
}
