package game.state;

import game.injector.AbilityInjector;
import game.statefulCreature.StatefulCreature;

public class IceState extends State{

    private static final double PROB_TO_CORRUPT = 50;

    /**
     * The constructor of the IceState class.
     * @param stateOwner the Stateful Creature that possess this state
     */
    public IceState(StatefulCreature stateOwner) {
        super(stateOwner);
    }

    /**
     * Provides the next state to be switched to based on predetermined chances.
     */
    @Override
    public void nextState() {
        int roll = randomPercentage();

        if (roll < PROB_TO_CORRUPT) {
            this.stateOwner.switchState(new IceState(this.stateOwner));
        }
    }

    /**
     * Remove the Effect of the IceState for the stateful creature,
     * used when this state has been switched to another state.
     */
    @Override
    public void removeEffect() {
        stateOwner.disableAbility(AbilityInjector.getCanIgniteSurrounding());
    }

    /**
     * Apply the Effect of this IceState for the stateful creature
     * used when the state has been switched to this(IceState).
     */
    @Override
    public void applyEffect() {
        stateOwner.enableAbility(AbilityInjector.getCanIgniteSurrounding());
    }
}
