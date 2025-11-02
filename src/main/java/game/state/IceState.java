package game.state;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.Location;
import game.ability.TimeHandle;
import game.injector.AbilityInjector;
import game.statefulCreature.StatefulCreature;

/**
 * FireState is a state that have its respective effect to the owner
 * It can apply frostbite effect when attacking
 *
 * @author Tan Le Han
 * @version 1.0
 * @since 2025-10-8
 */
public class IceState extends State{

    private static final double PROB_TO_GROW = 50;

    /**
     * The constructor of the IceState class.
     * @param stateOwner the Stateful Creature that possess this state
     */
    public IceState(StatefulCreature stateOwner) {
        super(stateOwner);
        this.delayInactive = TimeHandle.DELAY;
    }

    /**
     * Provides the next state to be switched to based on predetermined chances.
     */
    @Override
    public void nextState() {
        int roll = randomPercentage();

        if (roll < PROB_TO_GROW) {
            this.stateOwner.switchState(new GrowState(this.stateOwner));
            this.deActive();
        }
    }

    /**
     * Remove the Effect of the IceState for the stateful creature,
     * used when this state has been switched to another state.
     */
    @Override
    public void removeEffect() {
        stateOwner.disableAbility(AbilityInjector.getCanFrostbiteTarget());
    }

    /**
     * Apply the Effect of this IceState for the stateful creature
     * used when the state has been switched to this(IceState).
     */
    @Override
    public void applyEffect(GameEntity gameEntity, Location location) {
        stateOwner.enableAbility(AbilityInjector.getCanFrostbiteTarget());
    }
}
