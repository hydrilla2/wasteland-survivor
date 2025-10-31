package game;

import edu.monash.fit2099.engine.actors.Actor;
import game.api.TriviaRewardSystem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link TriviaRewardSystem}.
 * Covers correct / incorrect / invalid input cases deterministically
 * using mocked {@link Actor} and simulated System.in input.
 */
public class TriviaRewardSystemTest {

    private TriviaRewardSystem system;
    private Actor mockActor;

    @BeforeEach
    public void setUp() {
        system = new TriviaRewardSystem();
        mockActor = mock(Actor.class);
    }

    @Test
    public void shouldApplyRewardWhenAnswerCorrect() {
        // Simulate user choosing option 1 for reward
        System.setIn(new ByteArrayInputStream("1\n".getBytes()));

        String result = system.applyResult(mockActor, true, "N/A");

        verify(mockActor, atLeastOnce()).heal(anyInt());
        assertTrue(result.contains("healed"));
    }

    @Test
    public void shouldApplyPunishmentWhenAnswerIncorrect() {
        // Simulate user choosing option 1 for punishment
        System.setIn(new ByteArrayInputStream("1\n".getBytes()));

        String correctAnswer = "Nathan Steele";
        String result = system.applyResult(mockActor, false, "N/A");

        verify(mockActor, atLeastOnce()).hurt(anyInt());
        assertTrue(result.contains("decrease HP"));
    }

    @Test
    public void shouldHandleInvalidInputAndRetry() {
        // Simulate entering invalid 0, then valid 1
        System.setIn(new ByteArrayInputStream("0\n1\n".getBytes()));

        String result = system.applyResult(mockActor, true, "N/A");

        verify(mockActor, atLeastOnce()).heal(anyInt());
        assertTrue(result.contains("healed"));
    }
}
