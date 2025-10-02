package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.interfaces.Flammable;


/**
 *
 * A status effect that applies burning damage to a Flammable object in a certain time.
 *
 * Most of the exit-checking logic were adapted from edu.monash.fit2099.demo.mars.capabilities.Burning which the author is
 * Adrian Kristanto
 *
 * @author Tan Ying Bin
 * @since 19/09/2025
 *
 */
public class Burning implements Status {

    /** duration of the burning effect. */
    private int duration;

    /** The flammable object is affected by this status. */
    private final Flammable flammable;

    /** The amount of damage applied each turn. */
    private int damage;

    /**
     * Constructor.
     *
     * @param flammable the flammable entity affected
     * @param duration  number of turns the burning lasts
     * @param damage    damage dealt per turn
     */
    public Burning(Flammable flammable,int duration,int damage) {
        this.flammable = flammable;
        this.duration = duration;
        this.damage = damage;
    }

    /**
     * Applies burn damage each turn and decreases duration.
     *
     * @param gameEntity the game entity holds this status
     * @param location   the location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (this.duration <= 0) {
            return;
        }
        if (flammable != null) {
            flammable.burn(this.damage);
            this.duration--;
            System.out.println(this);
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
        return "Burning (" + this.duration + " turns remaining)";
    }

}
