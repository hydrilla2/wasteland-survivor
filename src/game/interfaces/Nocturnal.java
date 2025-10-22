package game.interfaces;

/**
 * Interface for creatures that gain enhanced abilities during nighttime.
 * Primarily used by zombies to become more dangerous after dark.
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-10-23
 */
public interface Nocturnal {
    /**
     * Activates enhanced night mode abilities.
     * Called when night begins.
     */
    void activateNightMode();

    /**
     * Deactivates night mode, returning to normal daytime state.
     * Called when day begins.
     */
    void deactivateNightMode();
}