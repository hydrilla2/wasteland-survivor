package game.state;

import game.injector.AbilityInjector;
import game.statefulCreature.StatefulCreature;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class FireState extends State{
    private final List<State> nextStates;
    private final double PROB_TO_ICE;
    private final double PROB_TO_LIGHTNING;
    private final double[] cumulative;


    public FireState(StatefulCreature stateOwner) {
        super(stateOwner);

        PROB_TO_ICE = 0.5;
        PROB_TO_LIGHTNING = 0.25;
        this.nextStates = List.of(IceState, CorruptState, this);
        this.cumulative = new double[] {
                PROB_TO_ICE,                 // e.g. 0.5 -> threshold 0.5
                PROB_TO_ICE + PROB_TO_LIGHTNING, // e.g. 0.75 -> threshold 0.75
                1.0
        };
    }

    /**
     * @return
     */
    @Override
    public State nextState() {
        double r = ThreadLocalRandom.current().nextDouble(); // [0.0, 1.0)
        for (int i = 0; i < cumulative.length; i++) {
            if (r < cumulative[i]) {
                return nextStates.get(i);
            }
        }
        // unreachable if cumulative last element == 1.0, but safe fallback:
        return this;
    }

    /**
     *
     */
    @Override
    public void removeEffect() {
        stateOwner.disableAbility(AbilityInjector.getCanIgniteSurrounding());
    }

    /**
     *
     */
    @Override
    public void applyEffect() {
        stateOwner.enableAbility(AbilityInjector.getCanIgniteSurrounding());
    }
}
