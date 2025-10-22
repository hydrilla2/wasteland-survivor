package game.interfaces;

/**
 * Interface for creatures that are active during daytime and seek shelter at night.
 * Used by animals to implement flee behavior during nighttime.
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-10-24
 */
public interface Diurnal {
    /**
     * Makes the creature seek shelter by fleeing from threats.
     * Called when night begins.
     */
    void seekShelter();

    /**
     * Resumes normal daytime activity patterns.
     * Called when day begins.
     */
    void resumeNormalActivity();
}