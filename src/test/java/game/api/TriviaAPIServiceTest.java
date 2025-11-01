package game.api;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

/**
 * Unit test for TriviaAPIService.
 * Covers REQ5 (API integration) with three distinct test cases:
 *  - Normal (successful fetch)
 *  - Edge (token exhausted)
 *  - Failure (network down)
 *
 * @author Hng Wei En
 * @version 2.0
 * @since 2025-10-31
 */
public class TriviaAPIServiceTest {

    /**
     * Service under test (API integration handler).
     */
    private TriviaAPIService triviaAPIService;

    /**
     * Mocked network client to simulate API responses.
     */
    private TriviaNetworkClient mockNetworkClient;

    /**
     * Mocked parser to simulate question decoding.
     */
    private TriviaParser mockParser;

    /**
     * Sets up a fresh {@link TriviaAPIService} instance before each test,
     * injecting mocked network and parser dependencies via reflection.
     */
    @BeforeEach
    void setUp() {
        mockNetworkClient = mock(TriviaNetworkClient.class);
        mockParser = mock(TriviaParser.class);

        triviaAPIService = new TriviaAPIService() {
            {
                try {
                    var clientField = TriviaAPIService.class.getDeclaredField("networkClient");
                    clientField.setAccessible(true);
                    clientField.set(this, mockNetworkClient);

                    var parserField = TriviaAPIService.class.getDeclaredField("parser");
                    parserField.setAccessible(true);
                    parserField.set(this, mockParser);
                } catch (Exception ignored) {}
            }
        };
    }

    /**
     * Normal case:
     * Verifies that when the API successfully returns valid trivia questions,
     * the service correctly parses and provides the question to the caller.
     *
     * @throws Exception if any mock interaction fails
     */
    @Test
    void testFetchDataReturnsQuestionOnSuccess() throws Exception{
        JSONObject mockResponse = new JSONObject()
                .put("response_code", 0)
                .put("results", List.of());

        when(mockNetworkClient.fetchJson(anyString())).thenReturn(mockResponse);
        when(mockParser.parseQuestions(any(JSONObject.class)))
                .thenReturn(List.of(new TriviaQuestion("Q1", List.of("A", "B"), "A")));

        triviaAPIService.refillCache();
        TriviaQuestion question = triviaAPIService.fetchData();

        assertEquals("Q1", question.getQuestion());
    }

    /**
     * Edge case:
     * Verifies that when the Open Trivia API returns response code 4
     * (token exhausted), the service triggers a token reset request.
     *
     * @throws Exception if any mock interaction fails
     */
    @Test
    void testTokenResetTriggeredWhenResponseCodeIsFour() throws Exception{
        JSONObject exhaustedResponse = new JSONObject().put("response_code", 4);

        when(mockNetworkClient.fetchJson(contains("api.php"))).thenReturn(exhaustedResponse);
        when(mockNetworkClient.fetchJson(contains("api_token"))).thenReturn(
                new JSONObject().put("token", "new-token")
        );

        triviaAPIService.refillCache();

        verify(mockNetworkClient, atLeastOnce()).fetchJson(contains("reset"));
    }

    /**
     * Failure case:
     * Verifies that when a network error occurs during data fetching,
     * the service returns a fallback question instead of crashing.
     *
     * @throws Exception if any mock interaction fails
     */
    @Test
    void testFetchDataReturnsFallbackOnFailure() throws Exception{
        when(mockNetworkClient.fetchJson(anyString()))
                .thenThrow(new RuntimeException("Network down"));

        TriviaQuestion question = triviaAPIService.fetchData();

        assertEquals("Failed to load question.", question.getQuestion());
    }
}
