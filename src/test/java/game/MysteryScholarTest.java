package game;

import org.junit.jupiter.api.*;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.api.APIManager;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.*;

public class MysteryScholarTest {

    @Test
    public void shouldTriggerTriviaEveryFiveTurns() {
        APIManager api = mock(APIManager.class);
        MysteryScholar scholar = new MysteryScholar(api);
        Actor actor = mock(Actor.class);
        GameMap map = mock(GameMap.class);

        // Call 5 times to reach the interval
        for (int i = 0; i < 5; i++) {
            var actions = scholar.allowableActions(actor, "N", map);

            // On the 5th turn, execute the trivia action
            if (i == 4 ) {
                actions.get(0).execute(actor, map);
            }
        }

        verify(api, atLeastOnce()).update("trivia");
    }


    @Test
    public void shouldNotTriggerTriviaBeforeInterval() {
        APIManager api = mock(APIManager.class);
        MysteryScholar scholar = new MysteryScholar(api);
        Actor actor = mock(Actor.class);
        GameMap map = mock(GameMap.class);

        scholar.allowableActions(actor, "N", map);
        verify(api, never()).update("trivia");
    }

    @Test
    public void shouldHandleNullTriviaDataGracefully() {
        APIManager api = mock(APIManager.class);
        when(api.getData("trivia")).thenReturn(null);
        MysteryScholar scholar = new MysteryScholar(api);
        Actor actor = mock(Actor.class);
        GameMap map = mock(GameMap.class);

        assertDoesNotThrow(() -> scholar.allowableActions(actor, "N", map));
    }
}
