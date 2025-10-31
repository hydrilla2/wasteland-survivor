package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Location;
import game.interfaces.Flammable;

/**
 * A status effect that applies burning damage to a Flammable object over time.
 * <p>
 * This status effect requires the target to implement the {@link Flammable} interface
 * to handle burn damage appropriately.
 * <p>
 * Code adapted from edu.monash.fit2099.demo.mars.capabilities.Burning
 * by Adrian Kristanto
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-19
 */
public class Burning implements Status {

    /** Duration of the burning effect in turns */
    private int duration;

    /** The flammable object affected by this status */
    private final Flammable flammable;

    /** The amount of damage applied each turn */
    private final int damage;

    /**
     * Display instance used to output turns remaining messages to the console.
     */
    private Display display = new Display();

    /**
     * Constructs a new Burning status effect.
     *
     * @param flammable the flammable entity affected by burning
     * @param duration  number of turns the burning lasts
     * @param damage    damage dealt per turn
     */
    public Burning(Flammable flammable, int duration, int damage) {
        this.flammable = flammable;
        this.duration = duration;
        this.damage = damage;
    }

    /**
     * Applies burn damage each turn and decreases remaining duration.
     * Damage is only applied if the flammable object is not null and
     * the effect is still active.
     *
     * @param gameEntity the game entity that holds this status
     * @param location   the location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (flammable != null) {
            flammable.burn(this.damage);
            this.duration--;
            display.println("" + this);
        }
    }

    /**
     * Checks whether the burning effect is still active.
     *
     * @return true if duration is greater than zero, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return this.duration > 0;
    }

    /**
     * Returns a string representation of the burning status showing remaining duration.
     *
     * @return a description of the status including turns remaining
     */
    @Override
    public String toString() {
        return "Burning (" + this.duration + " turns remaining)";
    }
}