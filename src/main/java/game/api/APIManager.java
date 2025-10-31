package game.api;

import edu.monash.fit2099.engine.displays.Display;

import java.util.*;

/**
 * A high-level class responsible for managing and coordinating all
 * {@link ExternalAPIService} instances used in the game.
 *
 * @author Hng Wei En
 * @version 2.0
 * @since 2025-10-29
 */
public class APIManager {
    /**
     * Stores registered API services by their unique identifier.
     */
    private final Map<String, ExternalAPIService<?>> services = new HashMap<>();

    /**
     * Display used to print API activity feedback to the console.
     */
    private final Display display = new Display();

    /**
     * Registers a new {@link ExternalAPIService} with a given name.
     *
     * @param name      a unique name used to identify the API service
     * @param service   the API service instance to register
     * @param <T>     the type of data object returned by the API
     */
    public <T> void registerService(String name,
                                    ExternalAPIService<T> service) {
        services.put(name, service);
    }

    /**
     * Requests a data refresh from a specific API service by name.
     *
     * @param name  the unique name of the registered API service to update
     * @throws NullPointerException if no service is found under the provided name
     */
    public void update(String name) {
        ExternalAPIService<?> service = services.get(name);
        if (service == null)
            throw new NullPointerException("No API service registered under name: " + name);

        display.println("Fetching new data from " + service.getSourceName());
        service.fetchData();
    }

    /**
     * Retrieves data from a registered API service.
     *
     * @param name  the name of the registered service to query
     * @return      the latest available data object, or {@code null} if unavailable
     * @param <T>   the generic type of the data object fetched from the API
     */
    public <T> T getData(String name) {
        @SuppressWarnings("unchecked")
        ExternalAPIService<T> service =
                (ExternalAPIService<T>) services.get(name);
        return (service != null && service.isAvailable()) ? service.fetchData() : null;
    }
}
