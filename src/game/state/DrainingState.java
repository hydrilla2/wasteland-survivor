package game.state;

import edu.monash.fit2099.engine.actors.Behaviour;
import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.statefulCreature.StatefulCreature;
import game.status.Status;

/**
 * A state where the creature drains health from nearby actors each tick.
 *
 * When active, the creature can absorb health. It can randomly transition
 * to VerdantState or DestroyState based on a random percentage.
 */
public class DrainingState extends State{

    private int absorbHealthPoint;
    private final Behaviour drain;
    private final Status status = AbilityInjector.getAbsorbHealth();
    public static final int VERDANT_STATE_PERCENTAGE = 50;
    public static final int DESTROY_STATE_PERCENTAGE = 75;

    /**
     * Constructor
     *
     * @param stateOwner the creature that owns this state
     * @param absorbHealthPoint the amount of health points to absorb per action
     */
    public DrainingState(StatefulCreature stateOwner,int absorbHealthPoint){
        super(stateOwner);
        this.absorbHealthPoint = absorbHealthPoint;
        this.drain = BehaviourInjector.getDrainLifeBehaviour(this.absorbHealthPoint);
    }

    /**
     * Changes the next state based on a random percentage.
     */
    public void nextState(){
        int roll = randomPercentage();

        if (roll < VERDANT_STATE_PERCENTAGE) {
            this.stateOwner.switchState(new VerdantState(this.stateOwner));
        } else if (roll < DESTROY_STATE_PERCENTAGE) {
            this.stateOwner.switchState(new DestroyState(this.stateOwner));
        }
    }

    /**
     * Removes the effects of this state from the creature.
     */
    public void removeEffect(){
        this.stateOwner.disableAbility(status);
        this.stateOwner.removeBehaviour(1,drain);
    }

    /**
     * Applies the effects of this state to the creature.
     */
    public void applyEffect(){
        this.stateOwner.enableAbility(status);
        this.stateOwner.addBehaviour(1,drain);
    }

    /**
     * Showing information of this state
     *
     * @return a string that provides the information of this state
     */
    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
}
