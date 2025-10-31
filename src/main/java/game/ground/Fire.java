package game.ground;

import game.injector.StatusInjector;
import game.interfaces.Flammable;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A type of Ground that represents fire.
 * Fire exits a limited turns before turning back into Dirt.
 * While it exists, any Actor standing on it will be Flammable
 * and gain Burning status effect.
 *
 * Most of the exit-checking logic were adapted from edu.monash.fit2099.demo.mars.grounds.Crater which the author is
 * Adrian Kristanto
 *
 * @author Tan Ying Bin
 * @modified Tan Le Han
 * @since 19/9/2025
 */
public class Fire extends Ground {

    /** Number of turns the fire exits on the map. */
    private int existTurn;

    /** The damage value of fire. */
    private final int damage;

    /** The damage per turn while burning. */
    private final int damageTurn;

    /**
     * Constructor for Fire.
     * Initializes with the display character '^' and name "Fire".
     *
     * @param existTurn the remaining turn of the fire
     * @param damage the value of the damage of fire
     * @param damageTurn the exist turn of the damage
     */
    public Fire(int existTurn,int damage, int damageTurn){
        super('^', "Fire");
        this.existTurn = existTurn;
        this.damage = damage;
        this.damageTurn = damageTurn;
    }

    /**
     * Copy constructor.
     * Creates a new Fire with the same configuration as 'other', but independent state.
     * Note: This is done to remove connascence of position(pass object instead of multiple int values)
     *       and to provide defensive copy
     * @param other the Fire to copy
     */
    public Fire(Fire other) {
        super('^', "Fire"); // keep same display char and name
        this.existTurn = other.existTurn;
        this.damage = other.damage;
        this.damageTurn = other.damageTurn;
    }

    /**
     * Factory method that returns a fresh copy of this Fire.
     * Subclasses should override this to return their specific type.
     * Note: This is done to remove connascence of position(pass object instead of multiple int values)
     *       and to provide defensive copy.
     */
    public Fire copy() {
        return new Fire(this);
    }

    /**
     * Updates the state of this ground each turn.
     * Decreases existTurn by 1. When existTurn reaches 0, the fire
     * will be replaced with Dirt. If the location contains an actor that
     * is Flammable, the actor will have the Burning status.
     *
     * @param location the current location of the ground
     */
    @Override
    public void tick(Location location) {
        // When fire has expired, replace the ground with Dirt
        if (existTurn == 0) {
            location.setGround(new Dirt());
        }
        // feature: burn the actor when they step on the crater.
        if (location.containsAnActor()) {
            Flammable flammable = location.getActorAs(Flammable.class);
            if(flammable != null){
                location.getActor().addStatus(StatusInjector.getBurningStatus(flammable,damage,damageTurn));
            }
        }
        // Decrease fire's remaining lifespan
        existTurn--;
    }
}
