package game.state;

import game.statefulCreature.StatefulCreature;

public class HuntingState extends State{

    private static final double PROB_TO_GROW = 50;

    /**
     * The constructor of the HuntingState class.
     * @param stateOwner the Stateful Creature that possess this state
     */
    public HuntingState(StatefulCreature stateOwner) {
        super(stateOwner);
    }

    /**
     * Provides the next state to be switched to based on predetermined chances.
     */
    @Override
    public void nextState() {
        int roll = randomPercentage();

        if (roll < PROB_TO_GROW) {
            this.stateOwner.switchState(new HuntingState(this.stateOwner));
        }
    }

    /**
     * Remove the Effect of the HuntingState for the stateful creature,
     * used when this state has been switched to another state.
     */
    @Override
    public void removeEffect() {

    }

    /**
     * Apply the Effect of this HuntingState for the stateful creature
     * used when the state has been switched to this(HuntingState).
     */
    @Override
    public void applyEffect() {

    }
}
