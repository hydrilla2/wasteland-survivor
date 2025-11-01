package game.api;

import org.json.JSONObject;
import java.util.List;

/**
 * A generic interface defining how raw API JSON responses
 * are converted into strongly typed model objects.
 *
 * @param <T> the type of object that will be parsed from the API response
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-31
 */
public interface DataParser<T> {
    /**
     * Parses a JSON root object into one or more model instances.
     *
     * @param root the JSON response root object
     * @return a list of parsed objects of type {@code T}
     */
    public List<T> parseData(JSONObject root);
}
