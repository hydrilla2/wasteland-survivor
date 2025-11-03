package game.time;

/**
 * Helper class to display the current time (day or night) to the player.
 * Shows a sun symbol (☀) during the day and moon symbol (☾) at night,
 * along with the turn number.
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-10-28
 */
public class DayNightDisplay {
    /**
     * Gets the current time and turn information formatted for display.
     * <p>
     * The format includes a sun or moon symbol, followed by "Turn /10"
     *
     * @return A string representing the current day/night phase and turn count.
     */
    public static String getTimeDisplay() {
        TimeManager tm = TimeManager.getInstance();
        String symbol = tm.isNight() ? "☾" : "☀";
        return symbol + " Turn " + tm.getTurnInPhase() + "/10";
    }
}
