package game.state;

import edu.monash.fit2099.engine.actors.Behaviour;
import game.ground.Dirt;
import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.statefulCreature.StatefulCreature;
import game.status.Status;

/**
 * A state representing destruction.
 *
 * When active, the creature can destroy ground. It can randomly transition
 * to VerdantState or DrainingState each tick.
 */
public class DestroyState extends State {

    private final Behaviour behaviour = BehaviourInjector.getCreateGroundBehaviour(new Dirt(),"destroys");
    private final Status status = AbilityInjector.getCreateGround();
    public static final int VERDANT_STATE_PERCENTAGE = 50;
    public static final int DRAINING_STATE_PERCENTAGE = 75;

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
        } else if (roll < DRAINING_STATE_PERCENTAGE) {
            this.stateOwner.switchState(new DrainingState(this.stateOwner,50));
        }
    }

    /**
     * Removes the effects of this state from the creature.
     */
    @Override
    public void removeEffect() {
        this.stateOwner.disableAbility(status);
        this.stateOwner.removeBehaviour(1,behaviour);
    }

    /**
     * Applies the effects of this state to the creature.
     */
    public void applyEffect(){
        this.stateOwner.enableAbility(status);
        this.stateOwner.addBehaviour(1,behaviour);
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
