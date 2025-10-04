package game.statefulCreature;


import game.injector.BehaviourInjector;
import game.injector.StatusInjector;
import game.state.FireState;
import game.weapon.Claw;

public class Dragon extends StatefulCreature{

    /**
     * Constructor of the Dragon class
     */
    public Dragon() {
        super("Dragon", 'D', 100);
        this.setIntrinsicWeapon(new Claw());

        this.addBehaviour(1, BehaviourInjector.getIgniteSurroundingBehaviour());
        this.addBehaviour(2, BehaviourInjector.getAttackBehaviour());
        this.addBehaviour(22, BehaviourInjector.getWanderBehaviour());

        this.initState(new FireState(this));
        this.addStatus(StatusInjector.getStateStatus(this));
    }
}
