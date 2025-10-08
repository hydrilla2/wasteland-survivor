package game.statefulCreature;

import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.state.DestroyState;
import game.state.DrainingState;
import game.weapon.Wing;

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
        this.initStatus(new DrainingState(this));
        this.setIntrinsicWeapon(new Wing());
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.enableAbility(AbilityInjector.getCanAttack());
        this.addBehaviour(1,BehaviourInjector.getDrainLifeBehaviour(50));
        this.addBehaviour(2,BehaviourInjector.getAttackBehaviour());
        this.addBehaviour(3,BehaviourInjector.getWanderBehaviour());
    }
}
