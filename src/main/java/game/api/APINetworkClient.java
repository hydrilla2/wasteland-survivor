package game.api;

import org.json.JSONObject;
import java.io.IOException;

/**
 * Represents a generic API network client capable of fetching JSON data
 * from an external service endpoint.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-31
 */
public interface APINetworkClient {
    /**
     * Fetches and returns the JSON data from a specified URL.
     *
     * @param urlStr the endpoint URL to query
     * @return the fetched {@link JSONObject}
     * @throws IOException if the connection or reading fails
     */
    public JSONObject fetchJson(String urlStr) throws IOException;
}
