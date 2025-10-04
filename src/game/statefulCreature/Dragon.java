package game.statefulCreature;

import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.injector.StatusInjector;
import game.state.FireState;
import game.weapon.DragonBreath;

/**
 * Dragon class is a class that can changed state between
 * Fire, Ice, Grow overtime by predetermined chances.
 * Each state has their responding effect on the Dragon.
 */
public class Dragon extends StatefulCreature{

    /**
     * Constructor of the Dragon class
     */
    public Dragon() {
        super("Dragon", 'D', 100);

        this.enableAbility(AbilityInjector.getCanAttack());
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.enableAbility(AbilityInjector.getHostileToPlayer());

        this.setIntrinsicWeapon(new DragonBreath());

        this.addBehaviour(2, BehaviourInjector.getAttackBehaviour());
        this.addBehaviour(3, BehaviourInjector.getIgniteSurroundingBehaviour());
        this.addBehaviour(22, BehaviourInjector.getWanderBehaviour());

        this.initState(new FireState(this));
        this.addStatus(StatusInjector.getStateStatus(this));
    }
}
