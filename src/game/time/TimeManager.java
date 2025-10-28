package game.time;

/**
 * Singleton manager that tracks game time and day/night cycles.
 * Changes phase every 10 turns between day and night.
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-10-28
 */
public class TimeManager {
    private static TimeManager instance;
    private int currentTurn = 0;
    private boolean isNight = false;
    private static final int TURNS_PER_PHASE = 10;

    /**
     * Private constructor for the singleton pattern.
     */
    private TimeManager() {}

    /**
     * Gets the singleton instance of TimeManager.
     *
     * @return the TimeManager instance
     */
    public static TimeManager getInstance() {
        if (instance == null) {
            instance = new TimeManager();
        }
        return instance;
    }

    /**
     * Checks if it is currently nighttime.
     *
     * @return true if night, false if day
     */
    public boolean isNight() {
        return isNight;
    }

    /**
     * Gets the current turn number within the phase (0-9).
     *
     * @return current turn in phase
     */
    public int getCurrentTurn() {
        return currentTurn % TURNS_PER_PHASE;
    }

    /**
     * Gets the phase indicator symbol for UI display.
     *
     * @return "☾" for night, "☀" for day
     */
    public String getPhaseSymbol() {
        return isNight ? "☾" : "☀";
    }

    /**
     * Advances the turn counter and checks for phase transitions.
     * Call this once per game loop iteration.
     */
    public void advanceTurn() {
        currentTurn++;

        // Check if phase should change (every 10 turns)
        if (currentTurn % TURNS_PER_PHASE == 0) {
            isNight = !isNight; // Toggle phase
        }
    }

    /**
     * Resets the time manager (useful for testing).
     */
    public void reset() {
        currentTurn = 0;
        isNight = false;
    }
}
