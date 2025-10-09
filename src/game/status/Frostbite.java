package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Location;
import game.interfaces.Frostable;

/**
 * A status effect that applies frostbite damage to a {@link Frostable} object over time.
 *
 * <p>
 * Frostbite represents freezing damage caused by cold conditions, gradually weakening
 * the affected target.
 * </p>
 *
 * @author Hng Wei En
 * @since 29/09/2025
 * @version 1.0
 */
public class Frostbite implements Status {

    /** The remaining number of turns the frostbite effect will last. */
    private int duration;

    /** The {@link Frostable} object affected by this status. */
    private final Frostable frostable;

    /** The amount of damage applied each turn while frostbitten. */
    private int damage;

    /**
     * Display instance used to output turns remaining messages to the console.
     */
    private Display display = new Display();

    /**
     * Constructor.
     *
     * @param frostable the frostable entity affected by the frostbite
     * @param duration  the number of turns the frostbite effect lasts
     * @param damage    the amount of damage dealt each turn
     */
    public Frostbite(Frostable frostable, int duration, int damage){
        this.duration = duration;
        this.frostable = frostable;
        this.damage = damage;
    }

    /**
     * Applies frostbite damage to the frostable entity and decreases the remaining duration.
     *
     * @param gameEntity the entity holding this status
     * @param location   the location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (frostable != null) {
            frostable.frostbitten(this.damage);
            duration--;
            display.println("" + this);
        }
    }

    /**
     * Determines whether the frostbite status is still active.
     *
     * @return {@code true} if the duration is greater than zero,
     *         {@code false} otherwise
     */
    @Override
    public boolean isStatusActive() {
        return this.duration > 0;
    }

    /**
     * Returns a string representation of this status,
     * including the number of turns remaining.
     *
     * @return a description of the status
     */
    @Override
    public String toString() {
        return "Frostbite (" + this.duration + " turns remaining)";
    }
}
