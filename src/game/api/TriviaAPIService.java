package game.api;

import org.json.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class TriviaAPIService implements ExternalAPIService<TriviaQuestion>{
    private boolean available = false;

    private String token;                          // Session token for unique question tracking
    private final Queue<TriviaQuestion> cache = new LinkedList<>(); // Local cache
    private static final long COOLDOWN_MS = 10000; // 10 s minimum between requests
    private long lastFetch = 0;

    public TriviaAPIService() {
        requestToken(); // Fetch a session token at startup
    }

    @Override
    public TriviaQuestion fetchData() {
        long now = System.currentTimeMillis();
        if (!cache.isEmpty() && now - lastFetch < COOLDOWN_MS)
            return cache.poll();

        if (cache.isEmpty()) refillCache();
        lastFetch = now;
        return cache.isEmpty()
                ? new TriviaQuestion("Failed to load question.", List.of("N/A"), "N/A")
                : cache.poll();
    }

    /** Refill local cache with several questions at once */
    private void refillCache() {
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
            System.err.println("[TriviaAPIService] Failed: " + e.getMessage());
        }
    }

    /** Request a new token from the API */
    private void requestToken() {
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
            System.out.println("[TriviaAPIService] Token acquired: " + token);
        } catch (Exception e) {
            System.err.println("[TriviaAPIService] Token request failed: " + e.getMessage());
            token = null;
        }
    }

    /** Reset token when all questions are exhausted */
    private void resetToken() {
        try {
            if (token != null) {
                new URL("https://opentdb.com/api_token.php?command=reset&token=" + token)
                        .openStream().close();
                System.out.println("[TriviaAPIService] Token reset.");
            } else requestToken();
        } catch (Exception e) {
            System.err.println("[TriviaAPIService] Token reset failed: " + e.getMessage());
        }
    }

    private String htmlDecode(String s) {
        return URLDecoder.decode(s, StandardCharsets.UTF_8);
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public String getSourceName() {
        return "Open Trivia DB";
    }
}
