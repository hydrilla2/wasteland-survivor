package game.statefulCreature;

import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.state.DestroyState;
import game.weapon.Wing;

/**
 * Phoenix that has a state which can change over time.
 * The state can apply effects and be switched dynamically.
 *
 * @author TAN YING BIN
 * @version 1.0
 * @since 2025-10-9
 */
public class Phoenix extends StatefulCreature {

    /**
     * The health point will be absorbed by Phoenix
     */
    private int absorbHealthPoint = 50;

    /**
     * Constructor
     */
    public Phoenix(){
        super("Phoenix",'P',200);
        this.initStatus(new DestroyState(this));
        this.setIntrinsicWeapon(new Wing());
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.enableAbility(AbilityInjector.getCanAttack());
        this.addBehaviour(1,BehaviourInjector.getDrainLifeBehaviour(absorbHealthPoint));
        this.addBehaviour(2,BehaviourInjector.getAttackBehaviour());
        this.addBehaviour(3,BehaviourInjector.getWanderBehaviour());
    }
}
