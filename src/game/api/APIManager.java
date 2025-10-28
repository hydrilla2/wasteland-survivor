package game.api;

import java.util.*;

/**
 * A high-level class responsible for managing and coordinating all
 * {@link ExternalAPIService} instances used in the game.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-29
 */
public class APIManager {
    /** Stores registered API services by their unique identifier. */
    private final Map<String, ExternalAPIService<?>> services = new HashMap<>();

    /**
     * Registers a new {@link ExternalAPIService} with a given name.
     *
     * @param name      a unique name used to identify the API service
     * @param service   the API service instance to register
     */
    public void registerService(String name, ExternalAPIService<?> service) {
        services.put(name, service);
    }

    /**
     * Invokes {@link ExternalAPIService#fetchData()} on all registered services.
     * Called once per turn to refresh live data from all APIs.
     */
    public void updateAll() {
        for (ExternalAPIService<?> service : services.values()) {
            service.fetchData();
        }
    }

    /**
     * Retrieves data from a registered API service.
     *
     * @param name  the name of the registered service to query
     * @return  the latest data object from the service,
     *          or {@code null} if unavailable
     */
    public Object getData(String name) {
        ExternalAPIService<?> service = services.get(name);
        return (service != null && service.isAvailable()) ? service.fetchData() : null;
    }
}
