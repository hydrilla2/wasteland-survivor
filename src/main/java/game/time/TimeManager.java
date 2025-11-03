package game.time;

import java.util.ArrayList;
import java.util.List;

/**
 * Controls the day and night cycle in the game.
 * <p>
 * The world changes between Day and Night every 10 turns.
 * It also keeps track of all time-aware objects and updates them each turn.
 * </p>
 *
 * @author FARIDA
 * @version 1.2
 * @since 2025-10-28
 */
public class TimeManager implements TimeAware {

    /** The single instance of TimeManager */
    private static TimeManager instance;

    /** Number of turns passed since the start */
    private int turnCount = 0;

    /** Number of turns in each day or night phase */
    private static final int TURNS_PER_PHASE = 10;

    /** All objects that need to be updated every turn */
    private final List<TimeAware> timeAwareObjects = new ArrayList<>();

    /** Private constructor for singleton */
    private TimeManager() {}

    /**
     * Returns the single instance of TimeManager.
     *
     * @return instance of TimeManager
     */
    public static TimeManager getInstance() {
        if (instance == null) {
            instance = new TimeManager();
        }
        return instance;
    }

    /**
     * Increases the turn counter and updates all registered objects.
     */
    @Override
    public void advanceTurn() {
        turnCount++;
        notifyAllTimeAware();
    }

    /**
     * Registers a time-aware object to receive updates each turn.
     *
     * @param obj the object to register
     */
    public void register(TimeAware obj) {
        if (!timeAwareObjects.contains(obj)) {
            timeAwareObjects.add(obj);
        }
    }

    /**
     * Removes a time-aware object from updates.
     *
     * @param obj the object to remove
     */
    public void unregister(TimeAware obj) {
        timeAwareObjects.remove(obj);
    }

    /**
     * Updates all registered time-aware objects.
     */
    private void notifyAllTimeAware() {
        for (TimeAware obj : new ArrayList<>(timeAwareObjects)) {
            obj.advanceTurn();
        }
    }

    /**
     * Checks if it is currently night.
     *
     * @return true if night, false if day
     */
    public boolean isNight() {
        return ((turnCount / TURNS_PER_PHASE) % 2) == 1;
    }

    /**
     * Returns the turn number within the current 10-turn phase.
     *
     * @return current turn in phase
     */
    public int getTurnInPhase() {
        return (turnCount % TURNS_PER_PHASE) + 1;
    }

    /**
     * Resets turn count and clears registered objects.
     */
    public void reset() {
        turnCount = 0;
        timeAwareObjects.clear();
    }

    /**
     * Returns total number of turns since start.
     *
     * @return turn count
     */
    public int getTurnCount() {
        return turnCount;
    }
}
