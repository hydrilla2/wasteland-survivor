package game.api;

import org.junit.jupiter.api.*;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class APIManagerTest {

    @Test
    public void shouldReturnDataFromRegisteredService() {
        APIManager manager = new APIManager();
        ExternalAPIService<TriviaQuestion> service = mock(ExternalAPIService.class);
        when(service.isAvailable()).thenReturn(true);
        when(service.fetchData()).thenReturn(new TriviaQuestion("Q", java.util.List.of("A"), "A"));

        manager.registerService("trivia", service);
        TriviaQuestion q = manager.getData("trivia");
        assertEquals("Q", q.getQuestion());
    }

    @Test
    public void shouldReturnNullIfServiceUnavailable() {
        APIManager manager = new APIManager();
        ExternalAPIService<TriviaQuestion> service = mock(ExternalAPIService.class);
        when(service.isAvailable()).thenReturn(false);

        manager.registerService("trivia", service);
        assertNull(manager.getData("trivia"));
    }

    @Test
    public void shouldReturnNullForUnregisteredService() {
        APIManager manager = new APIManager();
        assertNull(manager.getData("nonexistent"));
    }
}
