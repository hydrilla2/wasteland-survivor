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
    private final APINetworkClient networkClient;

    /**
     * Parser responsible for decoding trivia questions.
     */
    private final DataParser<TriviaQuestion> parser;

    /**
     * Local cache to store multiple trivia questions to reduce API calls.
     */
    private final Queue<TriviaQuestion> cache = new LinkedList<>(); // Local cache

    /**
     * The name of the Trivia API.
     */
    private final String APIName = "Open Trivia DB";

    /**
     * Shared display instance for in-game messages.
     */
    private final Display display = new Display();

    /**
     * Constructs a {@code TriviaAPIService} with default components:
     * <ul>
     *   <li>{@link TriviaNetworkClient} for HTTP requests</li>
     *   <li>{@link TriviaParser} for decoding question data</li>
     * </ul>
     * <p>
     * This constructor is intended for use in the actual game.
     * For testing or extending to another API, use the
     * {@link #TriviaAPIService(APINetworkClient, DataParser)} constructor.
     */
    public TriviaAPIService() {
        this.networkClient = new TriviaNetworkClient();
        this.parser = new TriviaParser();
    }

    /**
     * Constructs a {@code TriviaAPIService} with the specified network client and parser.
     * <p>
     * This constructor is primarily used for testing or for supporting different API sources.
     * It immediately requests a session token upon creation.
     *
     * @param client  the network client responsible for HTTP requests
     * @param parser  the parser responsible for decoding question data
     */
    public TriviaAPIService(APINetworkClient client, DataParser<TriviaQuestion> parser) {
        this.networkClient = client;
        this.parser = parser;
        this.token = requestToken();  // Fetch a session token at startup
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
            String url = "https://opentdb.com/api.php?amount=10&category=9" +
                    "&difficulty=easy&encode=url3986&token=" + token;

            JSONObject root = networkClient.fetchJson(url);
            int code = root.getInt("response_code");

            if (code == 4) { // Token exhausted
                resetToken();
                return;
            }

            List<TriviaQuestion> questions = parser.parseData(root);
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
        return null;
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
        return APIName;
    }
}
