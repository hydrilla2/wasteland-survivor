package game.zombies;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Integration-style unit test to verify that {@link Zombification#zombify(Location, Actor)}
 * actually adds the correct type of {@link Zombie} to the {@link Location}.
 *
 * <p>
 * This test avoids static mocking by stubbing {@link GameMap} behaviour with a simple
 * in-test storage map so that {@link Location#addActor(Actor)} behaves as expected.
 * </p>
 *
 * @author Tan Le Han
 * @since 1/11/2025
 * @version 3.0
 */
public class ZombificationTest {

    /**
     * When an actor with max HP exactly at the threshold (200) is zombified,
     * a {@link ZombieTank} should be added to the {@link Location}.
     *
     * @throws GameEngineException if the underlying location/map operation fails
     */
    @Test
    public void zombify_withHpAtThreshold_addsZombieTankToLocation() throws GameEngineException {
        // Arrange
        GameMap mockMap = mock(GameMap.class);

        // Use an in-test storage to emulate GameMap storing actors by Location.
        Map<Location, Actor> actorsAtLocations = new HashMap<>();

        // Stub map.addActor(actor, location) to store the actor in the map
        doAnswer(invocation -> {
            Actor actor = invocation.getArgument(0);
            Location location = invocation.getArgument(1);
            actorsAtLocations.put(location, actor);
            return null; // addActor is void
        }).when(mockMap).addActor(any(Actor.class), any(Location.class));

        // Stub map.isAnActorAt(location) and getActorAt(location) to read from the storage
        when(mockMap.isAnActorAt(any(Location.class))).thenAnswer(invocation ->
                actorsAtLocations.containsKey(invocation.getArgument(0))
        );
        when(mockMap.getActorAt(any(Location.class))).thenAnswer(invocation ->
                actorsAtLocations.get(invocation.getArgument(0))
        );

        // Create the location backed by our mocked map
        Location location = new Location(mockMap, 0, 0);

        // Create a mocked infected actor
        Actor infected = mock(Actor.class);
        // When unconscious(...) is called, return some string (zombify reads it)
        when(infected.unconscious(any())).thenReturn("Actor fell unconscious");
        // Make the actor have exactly threshold HP
        when(infected.getMaximumAttribute(BaseAttributes.HEALTH)).thenReturn(200);

        // Act: perform zombification
        Zombification zombification = new Zombification();
        String result = zombification.zombify(location, infected);

        // Assert: location contains an actor and it is a ZombieTank
        assertTrue(location.containsAnActor(), "Location should contain an actor after zombify");
        assertNotNull(location.getActor(), "getActor() should not be null");
        assertEquals(ZombieTank.class, location.getActor().getClass(),
                "Expected a ZombieTank to be added at the location when HP is 200");

        // Optionally assert the returned message mentions the ZombieTank
        assertTrue(result.contains("Zombie Tank") || result.contains("ZombieTank"),
                "Returned message should mention the Zombie Tank");
    }
}