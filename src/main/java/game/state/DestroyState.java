package game.state;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.ground.Dirt;
import game.statefulCreature.StatefulCreature;

/**
 * A state representing destruction.
 *
 * When active, the creature can destroy ground. It can randomly transition
 * to VerdantState or DrainingState each tick.
 *
 * @author TAN YING BIN
 * @version 1.0
 * @since 2025-10-09
 */
public class DestroyState extends State {

    /** The probability (in %) to transition from DestroyState to VerdantState. */
    public static final int VERDANT_STATE_PERCENTAGE = 25;

    /** The probability (in %) to transition from DestroyState to DrainingState. */
    public static final int DRAINING_STATE_PERCENTAGE = 50;

    /**
     * Constructor.
     *
     * @param stateOwner the creature that owns this state
     */
    public DestroyState(StatefulCreature stateOwner){
        super(stateOwner);
    }

    /**
     * Changes the next state based on a random percentage.
     */
    public void nextState(){
        int roll = randomPercentage();

        if (roll < VERDANT_STATE_PERCENTAGE) {
            this.stateOwner.switchState(new VerdantState(this.stateOwner));
            this.deActive();
        } else if (roll < DRAINING_STATE_PERCENTAGE) {
            this.stateOwner.switchState(new DrainingState(this.stateOwner));
            this.deActive();
        }
    }

    /**
     * Applies the effects of this state to the creature.
     */
    public void applyEffect(GameEntity gameEntity, Location location){
        Ground oldGround =  location.getGround();
        Ground newGround = new Dirt();
        Display display = new Display();
        display.println(this.stateOwner + " destroys " + oldGround + " to " + newGround);
        location.setGround(newGround);
    }
}
