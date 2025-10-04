package game.state;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.statefulCreature.StatefulCreature;

/**
 * GrowState is a state that have its respective effect to the owner
 * It increases the max health of the owner by 5 everytime they reach this state.
 */
public class GrowState extends State{
    public static final int INCREASE_MAX_HEALTH_POINT = 5;

    private static final double PROB_TO_ICE = 50;
    private static final double PROB_TO_FIRE = 100;


    /**
     * The constructor of the GrowState class.
     * @param stateOwner the Stateful Creature that possess this state
     */
    public GrowState(StatefulCreature stateOwner) {
        super(stateOwner);
    }

    /**
     * Provides the next state to be switched to based on predetermined chances.
     * @return the next state to be switched to(same state if remains)
     */
    @Override
    public void nextState() {
        int roll = randomPercentage();

        if (roll < PROB_TO_ICE) {
            this.stateOwner.switchState(new IceState(this.stateOwner));
        } else if (roll < PROB_TO_FIRE) {
            this.stateOwner.switchState(new FireState(this.stateOwner));
        }
    }

    /**
     * Remove the Effect of the GrowState for the stateful creature,
     * used when this state has been switched to another state.
     */
    @Override
    public void removeEffect() {

    }

    /**
     * Apply the Effect of this GrowState for the stateful creature
     * used when the state has been switched to this(GrowState).
     */
    @Override
    public void applyEffect() {
        this.stateOwner.modifyStatsMaximum(
                BaseAttributes.HEALTH,
                ActorAttributeOperation.INCREASE,
                INCREASE_MAX_HEALTH_POINT
        );
    }
}
