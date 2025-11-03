package game.time;

/**
 * Represents any object that responds to the passage of time in the game.
 * <p>
 * For example, a campfire burning out or crops growing each turn.
 * </p>
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-11-03
 */
public interface TimeAware {

    /**
     * Called every turn to update the state of this object.
     */
    void advanceTurn();
}
