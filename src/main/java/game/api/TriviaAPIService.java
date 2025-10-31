package game.api;

import edu.monash.fit2099.engine.displays.Display;
import org.json.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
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
        requestToken(); // Fetch a session token at startup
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
            if (token == null) requestToken();
            String urlStr = "https://opentdb.com/api" +
                    ".php?amount=10&category9&difficulty=easy&encode=url3986&token=" + token;
            HttpURLConnection conn = (HttpURLConnection) new URL(urlStr).openConnection();
            conn.setRequestMethod("GET");

            StringBuilder sb = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null)
                    sb.append(line);
            }

            JSONObject root = new JSONObject(sb.toString());
            int code = root.getInt("response_code");

            if (code == 4) { // Token exhausted
                resetToken();
                refillCache();
                return;
            }

            JSONArray results = root.getJSONArray("results");
            for (int i = 0; i < results.length(); i++) {
                JSONObject q = results.getJSONObject(i);
                String question = htmlDecode(q.getString("question"));
                String correct = htmlDecode(q.getString("correct_answer"));
                JSONArray incorrect = q.getJSONArray("incorrect_answers");

                List<String> options = new ArrayList<>();
                options.add(correct);
                for (int j = 0; j < incorrect.length(); j++)
                    options.add(htmlDecode(incorrect.getString(j)));
                Collections.shuffle(options);
                cache.add(new TriviaQuestion(question, options, correct));
            }
            available = true;
        } catch (Exception e) {
            available = false;
            display.println("[TriviaAPIService] Failed: " + e.getMessage());
        }
    }

    /**
     * Requests a new session token from the API.
     */
    public void requestToken() {
        try {
            URL url = new URL("https://opentdb.com/api_token.php?command=request");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            StringBuilder sb = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null)
                    sb.append(line);
            }

            JSONObject json = new JSONObject(sb.toString());
            token = json.getString("token");
            display.println("[TriviaAPIService] Token acquired: " + token);
        } catch (Exception e) {
            display.println("[TriviaAPIService] Token request failed: " + e.getMessage());
            token = null;
        }
    }

    /**
     * Resets the current session token when all available questions have been used.
     */
    public void resetToken() {
        try {
            if (token != null) {
                new URL("https://opentdb.com/api_token.php?command=reset&token=" + token)
                        .openStream().close();
                display.println("[TriviaAPIService] Token reset.");
            } else requestToken();
        } catch (Exception e) {
            display.println("[TriviaAPIService] Token reset failed: " + e.getMessage());
        }
    }

    /**
     * Decodes a string that uses RFC 3986 URL encoding, converting encoded
     * symbols (e.g., {@code %27}) back to readable text.
     *
     * @param s the encoded string to decode
     * @return  the decoded string
     */
    public String htmlDecode(String s) {
        return URLDecoder.decode(s, StandardCharsets.UTF_8);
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
