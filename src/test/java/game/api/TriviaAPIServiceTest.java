package game.api;

import org.junit.jupiter.api.*;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class TriviaAPIServiceTest {

    @Test
    public void shouldReturnValidQuestion() {
        TriviaAPIService service = new TriviaAPIService();
        TriviaQuestion q = service.fetchData();
        assertNotNull(q);
        assertNotNull(q.getQuestion());
        assertTrue(q.getOptions().size() > 0);
    }

    @Test
    public void shouldHandleTokenResetGracefully() {
        TriviaAPIService spy = spy(new TriviaAPIService());
        doNothing().when(spy).resetToken();
        spy.fetchData();
        verify(spy, atMostOnce()).resetToken();
    }

    @Test
    public void shouldFallbackToErrorMessageOnFailure(){
        TriviaAPIService spy = spy(new TriviaAPIService());
        doThrow(new RuntimeException("Network fail")).when(spy).refillCache();
        TriviaQuestion q = spy.fetchData();
        assertEquals("Failed to load question.", q.getQuestion());
    }
}
