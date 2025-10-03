package game.statefulCreature;

import game.injector.BehaviourInjector;
import game.injector.StatusInjector;
import game.state.DestroyState;

/**
 * Phoenix that has a state which can change over time.
 * The state can apply effects and be switched dynamically.
 */
public class Phoenix extends StatefulCreature {

    /**
     * Constructor
     */
    public Phoenix(){
        super("Phoenix",'P',200);
        this.addBehaviour(22, BehaviourInjector.getWanderBehaviour());
        this.initState(new DestroyState(this));
        this.addStatus(StatusInjector.getStateStatus(this));
    }
}
