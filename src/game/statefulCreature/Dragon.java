package game.statefulCreature;


import edu.monash.fit2099.engine.actors.Actor;
import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.injector.StatusInjector;
import game.state.FireState;
import game.weapon.DragonBreath;

public class Dragon extends StatefulCreature{

    /**
     * Constructor of the Dragon class
     */
    public Dragon(Actor target) {
        super("Dragon", 'D', 100);

        this.enableAbility(AbilityInjector.getCanAttack());
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.enableAbility(AbilityInjector.getHostileToPlayer());

        this.setIntrinsicWeapon(new DragonBreath());

        this.addBehaviour(2, BehaviourInjector.getIgniteSurroundingBehaviour());
        this.addBehaviour(3, BehaviourInjector.getAttackBehaviour());
        this.addBehaviour(22, BehaviourInjector.getWanderBehaviour());

        this.initState(new FireState(this));
        this.addStatus(StatusInjector.getStateStatus(this));
    }
}
