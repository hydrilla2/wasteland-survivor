package game.animal;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import game.attribute.Attribute;
import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.weapon.Bite;

public class Crocodile extends Animal{

    public Crocodile(){
        super("Crocodile", 'B',300, 0.4);
        this.enableAbility(AbilityInjector.getCanAttack());
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.enableAbility(AbilityInjector.getHostileToPlayer());
        this.setIntrinsicWeapon(new Bite(80, "bites", 75, "bite"));
        this.addBehaviour(2, BehaviourInjector.getAttackBehaviour());
        this.addBehaviour(3, BehaviourInjector.getWanderBehaviour());
        this.addNewStatistic(Attribute.WARMTH, new BaseActorAttribute(55));

    }
    @Override
    public void addNewBehaviour(Actor tamer) {
        this.addBehaviour(1, BehaviourInjector.getGuardBehaviour());
        this.addBehaviour(2, BehaviourInjector.getCollectBehaviour());
        this.addBehaviour(3, BehaviourInjector.getFollowBehaviour(tamer));
        this.addBehaviour(4, BehaviourInjector.getWanderBehaviour());
    }

    /**
     * Creates a deep copy of this Bear instance.
     *
     * @return a new {@code Bear} instance with identical configuration
     */
    @Override
    public Animal copy(){
        return new Bear();
    }
}
