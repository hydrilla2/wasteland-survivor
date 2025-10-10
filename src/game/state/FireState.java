package game.state;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.Location;
import game.ability.TimeHandle;
import game.injector.AbilityInjector;
import game.statefulCreature.StatefulCreature;

/**
 * FireState is a state that have its respective effect to the owner
 * It can apply Burning effect when attacking
 * and has a new behaviour that ignites the surroundings.
 *
 * @author Tan Le Han
 * @version 1.0
 * @since 2025-10-09
 */
public class FireState extends State{

    /** Probability (in %) to transition to the IceState. */
    private static final double PROB_TO_ICE = 50;

    /** Probability (in %) to transition to the GrowState. */
    private static final double PROB_TO_GROW = 75;


    /**
     * The constructor of the FireState class.
     * @param stateOwner the Stateful Creature that possess this state
     */
    public FireState(StatefulCreature stateOwner) {
        super(stateOwner);
        this.delayInactive = TimeHandle.DELAY;
    }

    /**
     * Provides the next state to be switched to based on predetermined chances.
     */
    @Override
    public void nextState() {
        int roll = randomPercentage();

        if (roll < PROB_TO_ICE) {
            this.stateOwner.switchState(new IceState(this.stateOwner));
            this.deActive();
        } else if (roll < PROB_TO_GROW) {
            this.stateOwner.switchState(new GrowState(this.stateOwner));
            this.deActive();
        }
    }

    /**
     * Remove the Effect of the FireState for the stateful creature,
     * used when this state has been switched to another state.
     */
    @Override
    public void removeEffect() {
        stateOwner.disableAbility(AbilityInjector.getCanIgniteSurrounding());
        stateOwner.disableAbility(AbilityInjector.getCanBurnTarget());
    }

    /**
     * Apply the Effect of this FireState for the stateful creature
     * used when the state has been switched to this(FireState).
     */
    @Override
    public void applyEffect(GameEntity gameEntity, Location location) {
        stateOwner.enableAbility(AbilityInjector.getCanIgniteSurrounding());
        stateOwner.enableAbility(AbilityInjector.getCanBurnTarget());
    }
}
