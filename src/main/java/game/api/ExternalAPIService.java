package game.api;

/**
 * Represents a generic abstraction for any external API integration in the game.
 *
 * @param <T> The type of data returned by the API service
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-29
 */
public interface ExternalAPIService<T> {
    /**
     * Fetches live data from the external API source.
     *
     * @return The parsed data object retrieved from the API (never {@code null})
     */
    public T fetchData();

    /**
     * Indicates whether the API service is currently available or functioning properly.
     *
     * @return {@code true} if the last API call succeeded, {@code false} otherwise.
     */
    public boolean isAvailable();

    /**
     * Returns a short human-readable name describing the external API source.
     *
     * @return The name of the API provider.
     */
    public String getSourceName();
}
