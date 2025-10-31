package game.time;

/**
 * Singleton class that manages the day/night cycle in the game world.
 * The cycle alternates between day and night phases, with each phase lasting 10 turns.
 * This class tracks the current turn and provides methods to determine the current phase.
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-10-28
 */
public class TimeManager {

    /**
     * Singleton instance of TimeManager
     */
    private static TimeManager instance;

    /**
     * Total number of turns elapsed since game start
     */
    private int turnCount = 0;

    /**
     * Number of turns in each phase (day or night)
     */
    private static final int TURNS_PER_PHASE = 10;

    /**
     * Private constructor to prevent instantiation
     */
    private TimeManager() {}

    /**
     * Gets the singleton instance of TimeManager.
     * Creates the instance if it doesn't exist.
     *
     * @return the singleton TimeManager instance
     */
    public static TimeManager getInstance() {
        if (instance == null) {
            instance = new TimeManager();
        }
        return instance;
    }

    /**
     * Advances the turn counter by one.
     * This method should be called once per game turn.
     */
    public void advanceTurn() {
        turnCount++;
    }

    /**
     * Determines if it is currently nighttime.
     * The game alternates between day (turns 1-10, 21-30, etc.) and night (turns 11-20, 31-40, etc.).
     *
     * @return true if it is currently night, false if it is day
     */
    public boolean isNight() {
        return ((turnCount / TURNS_PER_PHASE) % 2) == 1;
    }

    /**
     * Gets the current turn number within the current phase.
     *
     * @return a number between 1 and 10 representing the turn within the current day or night phase
     */
    public int getTurnInPhase() {
        return (turnCount % TURNS_PER_PHASE) + 1;
    }

    /**
     * Resets the turn counter to zero.
     * Used primarily for testing purposes.
     */
    public void reset() {
        turnCount = 0;
    }
}