package game.interfaces;

/**
 * Interface for actors that respond to day/night transitions.
 * Implemented by Player, Zombie, and Animal to handle time-based behavior changes.
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-10-23
 */
public interface TimeAware {
    /**
     * Called when day phase begins.
     * Actors should restore normal daytime behavior.
     */
    void onDayStart();

    /**
     * Called when night phase begins.
     * Actors should activate nighttime behavior modifications.
     */
    void onNightStart();
}