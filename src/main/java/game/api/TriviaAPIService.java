package game.api;

import edu.monash.fit2099.engine.displays.Display;
import org.json.*;
import java.util.*;

/**
 * The {@code TriviaAPIService} class provides live trivia questions by connecting to
 * <a href="https://opentdb.com/">Open Trivia DB API</a>.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-29
 */
public class TriviaAPIService implements ExternalAPIService<TriviaQuestion>{
    /**
     * Indicates if the API connection is currently available.
     */
    private boolean available = false;

    /**
     * Session token to track unique questions and avoid duplicates.
     */
    private String token;

    /**
     * Network client responsible for performing HTTP requests.
     */
    private final TriviaNetworkClient networkClient = new TriviaNetworkClient();

    /**
     * Parser responsible for decoding trivia questions.
     */
    private final TriviaParser parser = new TriviaParser();

    /**
     * Local cache to store multiple trivia questions to reduce API calls.
     */
    private final Queue<TriviaQuestion> cache = new LinkedList<>(); // Local cache

    /**
     * Shared display instance for in-game messages.
     */
    private final Display display = new Display();

    /**
     * Constructs a new {@code TriviaAPIService} instance and immediately
     * requests a session token from the Open Trivia DB API.
     */
    public TriviaAPIService() {
        this.token = requestToken(); // Fetch a session token at startup
    }

    /**
     * Fetches a trivia question from the API or from the local cache.
     *
     * @return  a {@link TriviaQuestion} containing the question, options, and correct answer
     */
    @Override
    public TriviaQuestion fetchData() {
        if (!cache.isEmpty())
            return cache.poll();

        try {
            refillCache();
        } catch (Exception e) {
            available = false;
            display.println("[TriviaAPIService] Fetch failed: " + e.getMessage());
        }
        return cache.isEmpty()
                ? new TriviaQuestion("Failed to load question.", List.of("N/A"), "N/A")
                : cache.poll();
    }

    /**
     * Refills the local question cache by fetching multiple trivia questions at once
     * from the Open Trivia DB API using the current session token.
     */
    public void refillCache() {
        try {
            if (token == null) token = requestToken();
            String url = "https://opentdb.com/api.php?amount=10&category9" +
                    "&difficulty=easy&encode=url3986&token=" + token;

            JSONObject root = networkClient.fetchJson(url);
            int code = root.getInt("response_code");

            if (code == 4) { // Token exhausted
                resetToken();
                refillCache();
                return;
            }

            List<TriviaQuestion> questions = parser.parseQuestions(root);
            cache.addAll(questions);
            available = true;
            display.println("[TriviaAPIService] Cache refilled with "
                    + questions.size() + " questions.");
        } catch (Exception e) {
            available = false;
            display.println("[TriviaAPIService] Failed: " + e.getMessage());
        }
    }

    /**
     * Requests a new session token from the API.
     */
    public String requestToken() {
        try {
            JSONObject response = networkClient.fetchJson("https://opentdb" +
                    ".com/api_token.php?command=request");
            String token = response.getString("token");
            display.println("[TriviaAPIService] Token acquired: " + token);
            return token;
        } catch (Exception e) {
            display.println("[TriviaAPIService] Token request failed: " + e.getMessage());
            return null;
        }
    }

    /**
     * Resets the current session token when all available questions have been used.
     */
    public String resetToken() {
        try {
            if (token != null) {
                networkClient.fetchJson("https://opentdb.com/api_token" +
                    ".php?command=reset&token=" + token);
                display.println("[TriviaAPIService] Token reset.");
                return token;
            }
        } catch (Exception e) {
            display.println("[TriviaAPIService] Token reset failed: " + e.getMessage());
        }
        return resetToken();
    }

    /**
     * Checks whether the Trivia API is currently available.
     *
     * @return  {@code true} if the last fetch attempt succeeded;
     *          {@code false} otherwise
     */
    @Override
    public boolean isAvailable() {
        return available;
    }

    /**
     * Returns the source name of this API service.
     *
     * @return  the string literal {@code "Open Trivia DB"}
     */
    @Override
    public String getSourceName() {
        return "Open Trivia DB";
    }
}
