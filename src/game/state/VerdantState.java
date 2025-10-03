package game.state;

import edu.monash.fit2099.engine.actors.Behaviour;
import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.plant.HealingTree;
import game.statefulCreature.StatefulCreature;
import game.status.Status;

/**
 * A state representing a verdant, healthy environment.
 *
 * When active, the creature can plant HealingTrees. It can randomly transition
 * to DestroyState or DrainingState each tick.
 */
public class VerdantState extends State{

    private final Behaviour behaviour = BehaviourInjector.getCreateGroundBehaviour(new HealingTree(),"plants");
    private final Status status = AbilityInjector.getCreateGround();
    public static final int DESTROY_STATE_PERCENTAGE = 50;
    public static final int DRAINING_STATE_PERCENTAGE = 75;

    /**
     * Constructor.
     *
     * @param stateOwner the creature that owns this state
     */
    public VerdantState(StatefulCreature stateOwner){
        super(stateOwner);
    }

    /**
     * Changes the next state based on a random percentage.
     */
    public void nextState(){
        int roll = randomPercentage();

        if (roll < DESTROY_STATE_PERCENTAGE) {
            this.stateOwner.switchState(new DestroyState(this.stateOwner));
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
    @Override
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
