package game.api;

import org.json.JSONObject;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

/**
 * The {@code TriviaNetworkClient} class is responsible for performing low-level
 * HTTP GET requests to the Open Trivia DB API and returning the parsed JSON response.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-31
 */
public class TriviaNetworkClient implements APINetworkClient{
    /**
     * Executes an HTTP GET request to the specified URL and parses the result as
     * a {@link JSONObject}
     *
     * @param urlStr    the target URL string to fetch JSON data from
     * @return          a {@link JSONObject} containing the parsed API response
     * @throws IOException  if a network or input error occurs
     */
    public JSONObject fetchJson(String urlStr) throws IOException {
        HttpURLConnection conn = (HttpURLConnection) new URL(urlStr).openConnection();
        conn.setRequestMethod("GET");

        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null)
                sb.append(line);
        }

        return new JSONObject(sb.toString());
    }
}
