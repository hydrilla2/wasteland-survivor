package game.statefulCreature;


import game.injector.BehaviourInjector;
import game.injector.StatusInjector;
import game.state.FireState;

public class Dragon extends StatefulCreature{

    /**
     * Constructor of the Dragon class
     */
    public Dragon() {
        super("Dragon", 'D', 100);
        this.addBehaviour(2, BehaviourInjector.getIgniteSurroundingBehaviour());
        this.addBehaviour(22, BehaviourInjector.getWanderBehaviour());
        this.initState(new FireState(this));
        this.addStatus(StatusInjector.getStateStatus(this));
    }
}
