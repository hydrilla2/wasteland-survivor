package game.state;

import game.statefulCreature.StatefulCreature;

public class CorruptState extends State{

    private static final double PROB_TO_ICE = 50;
    private static final double PROB_TO_FIRE = 100;


    /**
     * The constructor of the CorruptState class.
     * @param stateOwner the Stateful Creature that possess this state
     */
    public CorruptState(StatefulCreature stateOwner) {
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
            this.stateOwner.switchState(new CorruptState(this.stateOwner));
        }
    }

    /**
     * Remove the Effect of the CorruptState for the stateful creature,
     * used when this state has been switched to another state.
     */
    @Override
    public void removeEffect() {

    }

    /**
     * Apply the Effect of this CorruptState for the stateful creature
     * used when the state has been switched to this(CorruptState).
     */
    @Override
    public void applyEffect() {

    }
}
