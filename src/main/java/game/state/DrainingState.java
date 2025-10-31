package game.state;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.Location;
import game.ability.TimeHandle;
import game.injector.AbilityInjector;
import game.statefulCreature.StatefulCreature;
import game.status.Status;

/**
 * A state where the creature drains health from nearby actors each tick.
 *
 * When active, the creature can absorb health. It can randomly transition
 * to VerdantState or DestroyState based on a random percentage.
 *
 * @author TAN YING BIN
 * @version 1.0
 * @since 2025-10-09
 */
public class DrainingState extends State{

    /** The probability (in %) to transition from DrainingState to VerdantState. */
    public static final int VERDANT_STATE_PERCENTAGE = 25;

    /** The probability (in %) to transition from DrainingState to DestroyState. */
    public static final int DESTROY_STATE_PERCENTAGE = 50;

    /** Status ensures the ability to absorb health from nearby actors. */
    private final Status status = AbilityInjector.getAbsorbHealth();

    /**
     * Constructor
     *
     * @param stateOwner the creature that owns this state
     */
    public DrainingState(StatefulCreature stateOwner){
        super(stateOwner);
        this.delayInactive = TimeHandle.DELAY;
    }

    /**
     * Changes the next state based on a random percentage.
     */
    public void nextState(){
        int roll = randomPercentage();

        if (roll < VERDANT_STATE_PERCENTAGE) {
            this.stateOwner.switchState(new VerdantState(this.stateOwner));
            this.deActive();
        } else if (roll < DESTROY_STATE_PERCENTAGE) {
            this.stateOwner.switchState(new DestroyState(this.stateOwner));
            this.deActive();
        }
    }

    /**
     * Removes the effects of this state from the creature.
     */
    public void removeEffect(){
        this.stateOwner.disableAbility(status);
    }

    /**
     * Applies the effects of this state to the creature.
     */
    public void applyEffect(GameEntity gameEntity, Location location){
        this.stateOwner.enableAbility(status);
    }


}
