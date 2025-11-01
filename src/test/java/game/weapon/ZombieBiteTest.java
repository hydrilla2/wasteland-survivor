package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.status.Infection;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link ZombieBite}.
 *
 * <p>
 * These tests verify that {@link ZombieBite} correctly applies or avoids infection
 * based on the attack outcome and infection status of the target.
 * No static mocking or external extensions are required; all tests use plain Mockito
 * mocks and subclass overrides to simulate infection behavior.
 * </p>
 *
 * <p>Test scenarios include:</p>
 * <ul>
 *     <li>When the attack hits and the target is not infected, infection status is added.</li>
 *     <li>When the attack misses, infection is not applied.</li>
 *     <li>When the target is already infected, no new infection status is applied.</li>
 * </ul>
 *
 * @author Tan Le Han
 * @version 3.0
 * @since 2025-11-01
 */
public class ZombieBiteTest {

    /**
     * A subclass of {@link ZombieBite} that allows deterministic control over hit rate
     * and the infection-checking logic without needing static mocking.
     *
     * <p>This class is used to simulate different infection states and to force
     * attacks to always hit or always miss for consistent testing.</p>
     */
    private static class TestZombieBite extends ZombieBite {
        /**
         * Constructs a test-specific ZombieBite instance with a forced hit rate.
         *
         * @param infectDuration the duration of the infection status effect
         * @param infectZombifyChance the chance of zombification per turn
         * @param forcedHitRate deterministic hit rate for testing (0 = always miss, 100 = always hit)
         */
        TestZombieBite(int infectDuration, double infectZombifyChance, int forcedHitRate) {
            super(infectDuration, infectZombifyChance);
            this.hitRate = forcedHitRate;
        }
    }

    /**
     * Tests that when the attack successfully hits and the target is not already infected,
     * the target gains an {@link Infection} status, and the result string mentions infection.
     */
    @Test
    public void attack_hits_and_targetNotInfected_addsInfectionStatus_and_returnsInfectionMessage() {
        // Arrange
        Actor attacker = mock(Actor.class);
        Actor target = mock(Actor.class);
        GameMap map = mock(GameMap.class);

        // Force hit (100% chance)
        TestZombieBite bite = new TestZombieBite(3, 0.5, 100) {
            @Override
            protected boolean isTargetInfected(Actor t) {
                return false; // simulate a healthy (uninfected) target
            }

            @Override
            protected Infection createInfectionStatus(Actor t) {
                return mock(Infection.class); // return a dummy Infection instance
            }
        };

        // Act
        String result = bite.attack(attacker, target, map);

        // Assert
        assertTrue(result.contains("is now infected"),
                "Expected attack result to mention the target being infected");
        verify(target, times(1)).addStatus(any(Infection.class));
    }

    /**
     * Tests that when the attack misses, no infection is applied and
     * no call is made to add infection status to the target.
     */
    @Test
    public void attack_misses_doesNotAddInfectionStatus() {
        // Arrange
        Actor attacker = mock(Actor.class);
        Actor target = mock(Actor.class);
        GameMap map = mock(GameMap.class);

        // Force miss (0% chance)
        TestZombieBite bite = new TestZombieBite(3, 0.5, 0);

        // Act
        String result = bite.attack(attacker, target, map);

        // Assert
        assertTrue(result.contains("misses"), "Expected attack result to indicate a miss");
        verify(target, never()).addStatus(any(Infection.class));
    }

    /**
     * Tests that when the attack hits but the target is already infected,
     * no new infection is applied and the result string does not mention infection.
     */
    @Test
    public void attack_hits_but_targetAlreadyInfected_doesNotAddAnotherStatus() {
        // Arrange
        Actor attacker = mock(Actor.class);
        Actor target = mock(Actor.class);
        GameMap map = mock(GameMap.class);

        // Force hit (100% chance)
        TestZombieBite bite = new TestZombieBite(3, 0.5, 100) {
            @Override
            protected boolean isTargetInfected(Actor t) {
                return true; // simulate target already infected
            }
        };

        // Act
        String result = bite.attack(attacker, target, map);

        // Assert
        assertFalse(result.contains("is now infected"),
                "Expected no infection message when target is already infected");
        verify(target, never()).addStatus(any(Infection.class));
    }
}
