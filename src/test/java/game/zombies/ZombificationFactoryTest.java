package game.zombies;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link ZombificationFactory}.
 *
 * These tests verify that {@code ZombificationFactory.createZombie(Actor)} returns
 * the correct concrete {@link Zombie} subclass based on the supplied actor's
 * maximum health attribute.
 *
 * Mockito is used to provide a lightweight mock {@link Actor} whose
 * their max hp can be controlled
 *
 * @author Tan Le Han
 * @since 1/11/2025
 * @version 3.0
 * @see ZombificationFactory
 */
public class ZombificationFactoryTest {

    /**
     * Verifies that an actor whose maximum HP is exactly equal to the tank
     * threshold (200) produces a {@link ZombieTank}.
     *
     * <p>
     * Arrange: a mocked {@link Actor} returning 200 for its maximum HP. <br>
     * Act: call {@link ZombificationFactory#createZombie(Actor)}. <br>
     * Assert: the returned {@link Zombie} is exactly an instance of {@link ZombieTank}.
     * </p>
     */
    @Test
    public void createZombie_withHpExactlyAtThreshold_returnsZombieTank() {
        // Arrange
        Actor mockActor = mock(Actor.class);
        when(mockActor.getMaximumAttribute(BaseAttributes.HEALTH)).thenReturn(200);

        // Act
        Zombie created = ZombificationFactory.createZombie(mockActor);

        // Assert
        assertNotNull(created, "Factory must not return null");
        assertEquals(ZombieTank.class, created.getClass(),
                "Expected exactly a ZombieTank when Actor max HP is above 200");
    }


    /**
     * Verifies that an actor whose maximum HP is below the tank threshold
     * produces a {@link ZombieInfector}.
     *
     * <p>
     * Arrange: a mocked {@link Actor} returning 199 for its maximum HP. <br>
     * Act: call {@link ZombificationFactory#createZombie(Actor)}. <br>
     * Assert: the returned {@link Zombie} is exactly an instance of {@link ZombieInfector}.
     * </p>
     */
    @Test
    public void createZombie_withHpBelowThreshold_returnsZombieInfector() {
        Actor mockActor = mock(Actor.class);
        when(mockActor.getMaximumAttribute(BaseAttributes.HEALTH)).thenReturn(199);

        Zombie created = ZombificationFactory.createZombie(mockActor);

        assertNotNull(created, "Factory must not return null");
        assertEquals(ZombieInfector.class, created.getClass(),
                "Expected a ZombieInfector when actor max HP is below 200");
    }
}