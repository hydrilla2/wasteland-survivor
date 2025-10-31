package game.time;

/**
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-10-28
 */
public class DayNightDisplay {

    public static String getTimeDisplay() {
        TimeManager tm = TimeManager.getInstance();
        String symbol = tm.isNight() ? "☾" : "☀";
        return symbol + " Turn " + tm.getTurnInPhase() + "/10";
    }
}