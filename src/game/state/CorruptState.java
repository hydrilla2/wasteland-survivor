package game.state;

import game.injector.AbilityInjector;
import game.statefulCreature.StatefulCreature;
import game.state.*;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class CorruptState extends State{

    private final List<State> nextStates;
    private final double PROB_TO_ICE;
    private final double PROB_TO_FIRE;
    private final double[] CUMULATIVE;


    /**
     * The constructor of the FireState class.
     * @param stateOwner the Stateful Creature that possess this state
     */
    public CorruptState(StatefulCreature stateOwner) {
        super(stateOwner);

        PROB_TO_ICE = 0.5;
        PROB_TO_FIRE = 0.5;
        this.nextStates = List.of(new IceState(),new FireState(), this);
        this.CUMULATIVE = new double[] {
                PROB_TO_ICE,                 // e.g. 0.5 -> threshold 0.5
                PROB_TO_ICE + PROB_TO_FIRE, // e.g. 1.0 -> threshold 1.0
        };
    }

    /**
     * Provides the next state to be switched to based on predetermined chances.
     * @return the next state to be switched to(same state if remains)
     */
    @Override
    public State nextState() {
        double random = ThreadLocalRandom.current().nextDouble(); // [0.0, 1.0)
        for (int index = 0; index < CUMULATIVE.length; index++) {
            if (random < CUMULATIVE[index]) {
                return nextStates.get(index);
            }
        }
        // unreachable if cumulative last element == 1.0, but safe fallback:
        return this;
    }

    /**
     * Remove the Effect of the FireState for the stateful creature,
     * used when this state has been switched to another state.
     */
    @Override
    public void removeEffect() {

    }

    /**
     * Apply the Effect of this FireState for the stateful creature
     * used when the state has been switched to this(FireState).
     */
    @Override
    public void applyEffect() {

    }
}
