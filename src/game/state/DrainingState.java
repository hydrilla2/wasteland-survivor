package game.state;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.Location;
import game.injector.AbilityInjector;
import game.statefulCreature.StatefulCreature;
import game.status.Status;

/**
 * A state where the creature drains health from nearby actors each tick.
 *
 * When active, the creature can absorb health. It can randomly transition
 * to VerdantState or DestroyState based on a random percentage.
 */
public class DrainingState extends State{

    private final Status status = AbilityInjector.getAbsorbHealth();
    public static final int VERDANT_STATE_PERCENTAGE = 50;
    public static final int DESTROY_STATE_PERCENTAGE = 75;

    /**
     * Constructor
     *
     * @param stateOwner the creature that owns this state
     */
    public DrainingState(StatefulCreature stateOwner){
        super(stateOwner);
    }

    /**
     * Changes the next state based on a random percentage.
     */
    public void nextState(){
        int roll = randomPercentage();

        if (roll < VERDANT_STATE_PERCENTAGE) {
            this.stateOwner.switchStatus(new VerdantState(this.stateOwner));
            this.deActive();
        } else if (roll < DESTROY_STATE_PERCENTAGE) {
            this.stateOwner.switchStatus(new DestroyState(this.stateOwner));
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
