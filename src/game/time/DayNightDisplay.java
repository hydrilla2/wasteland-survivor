package game.time;

/**
 * Helper class that formats day/night display information.
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-10-28
 */
public class DayNightDisplay {

    /**
     * Gets the formatted time display string.
     *
     * @return formatted string showing phase symbol and turn count
     */
    public static String getTimeDisplay() {
        TimeManager tm = TimeManager.getInstance();
        return tm.getPhaseSymbol() + " Turn " + (tm.getCurrentTurn() + 1) + "/10";
    }
}