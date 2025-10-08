package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Location;
import game.interfaces.Poissonable;

/**
 * A status effect that applies poison damage to a {@link Poissonable} object over time.
 * <p>
 * Poison represents a lingering toxic effect that continuously weakens the target
 * until the effect wears off.
 * </p>
 *
 * @author NG MING JUN
 * @since 30/09/2025
 * @version 1.0
 */
public class Poissonate implements Status {

    /** The remaining number of turns the poison effect will last. */
    private int duration;

    /** The {@link Poissonable} object affected by this status. */
    private final Poissonable poissonable;

    /** The amount of damage applied each turn. */
    private int damage;

    /**
     * Display instance used to output turns remaining messages to the console.
     */
    private Display display = new Display();

    /**
     * Constructor
     *
     * @param poissonable the entity affected by the poison
     * @param duration    the number of turns the poison effect lasts
     * @param damage      the amount of damage dealt each turn
     */
    public Poissonate(Poissonable poissonable,int duration,int damage) {
        this.poissonable = poissonable;
        this.duration = duration;
        this.damage = damage;
    }

    /**
     * Applies burn poison damage each turn and decreases duration.
     *
     * @param gameEntity the game entity holds this status
     * @param location   the location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (poissonable != null) {
            poissonable.poissonate(this.damage);
            this.duration--;
            display.println("" + this);
        }
    }

    /**
     * Checks whether the burning effect has expired.
     *
     * @return true if duration is larger than zero, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return this.duration > 0;
    }

    /**
     *
     * @return a description of the status
     */
    @Override
    public String toString() {
        return "Poisson (" + this.duration + " turns remaining)";
    }

}