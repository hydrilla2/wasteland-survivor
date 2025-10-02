package game.animal;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import game.ability.Abilities;
import game.attribute.Attribute;
import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.interfaces.Flammable;
import game.interfaces.Poissonable;
import game.interfaces.Frostable;
import game.weapon.Claw;

/**
 * A Bear attacks players, and hostile to the player, and can wander.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class Bear extends Animal implements Flammable, Frostable,Poissonable {

    /**
     * Creates a Bear with default HP and attack and wander behaviours and hostile
     * to the player with bite intrinsic weapon.
     */
    public Bear() {
        super("Bear", 'B', 200, 0.4);
        this.enableAbility(AbilityInjector.getCanAttack());
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.enableAbility(AbilityInjector.getHostileToPlayer());
        this.enableAbility(AbilityInjector.getCanBeSpawn());
        this.setIntrinsicWeapon(new Claw());
        this.addBehaviour(2, BehaviourInjector.getAttackBehaviour());
        this.addBehaviour(3, BehaviourInjector.getWanderBehaviour());
        this.addNewStatistic(Attribute.WARMTH, new BaseActorAttribute(50));
        this.addNewStatistic(Attribute.HYDRATION, new BaseActorAttribute(30));
    }

    /**
     * Adds new behaviour to the animal based on the priority when be tamed.
     * Bear can guard,collect,follow and wander
     *
     * @param tamer the actor that tame the animal successfully
     */
    @Override
    public void addNewBehaviour(Actor tamer) {
        this.addBehaviour(1, BehaviourInjector.getGuardBehaviour());
        this.addBehaviour(2, BehaviourInjector.getCollectBehaviour());
        this.addBehaviour(3, BehaviourInjector.getFollowBehaviour(tamer));
        this.addBehaviour(4, BehaviourInjector.getWanderBehaviour());
    }

    @Override
    public Animal copy(){
        return new Bear();
    }

    /**
     * Applies burn damage to the Bear.
     *
     * @param damage the amount of damage to be applied
     */
    @Override
    public void burn(int damage) {
        this.hurt(damage);
        System.out.println(this + " takes " + damage + " burn damage!");
    }

    /**
     * Applies frostbite damage to the bear, reducing its warmth level.
     *
     * @param damage the amount of warmth reduction
     */
    public void frostbitten(int damage) {
        this.modifyAttribute(Attribute.WARMTH,
                ActorAttributeOperation.DECREASE,damage);
        System.out.println(this + " is frostbitten, decreasing warmth level " +
                "by " + damage + "!");
    }

    /**
     * Applies poison damage to the bear.
     *
     * @param damage the amount of poison damage to apply
     */
    @Override
    public void poissonate(int damage){
        this.hurt(damage);
        System.out.println(this + " takes " + damage + " poisson damage!");
    }
}