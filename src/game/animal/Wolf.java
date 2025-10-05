package game.animal;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import game.ability.Abilities;
import game.attribute.Attribute;
import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.interfaces.Flammable;
import game.interfaces.Frostable;
import game.interfaces.Poissonable;
import game.weapon.Bite;

/**
 * A wolf attacks players, and hostile to the player, and can wander.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class Wolf extends Animal implements Flammable,Frostable, Poissonable {

    /**
     * Creates a Wolf with default HP and attack and wander behaviours and hostile to the player with bite intrinsic weapon.
     */
    public Wolf() {
        super("Wolf", 'e', 100, 0.5);
        this.enableAbility(AbilityInjector.getCanAttack());
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.enableAbility(AbilityInjector.getHostileToPlayer());
        this.enableAbility(AbilityInjector.getCanBeSpawn());
        this.setIntrinsicWeapon(new Bite());
        this.addBehaviour(2, BehaviourInjector.getAttackBehaviour());
        this.addBehaviour(3, BehaviourInjector.getWanderBehaviour());
        this.addNewStatistic(Attribute.WARMTH, new BaseActorAttribute(25));
        this.addNewStatistic(Attribute.HYDRATION, new BaseActorAttribute(30));
    }

    /**
     * Adds new behaviour to the animal based on the priority when be tamed.
     * Wolf can guard, collect, follow and wander.
     *
     * @param tamer the actor that tames the animal successfully
     */
    @Override
    public void addNewBehaviour(Actor tamer) {
        this.addBehaviour(1, BehaviourInjector.getGuardBehaviour());
        this.addBehaviour(2, BehaviourInjector.getCollectBehaviour());
        this.addBehaviour(3, BehaviourInjector.getFollowBehaviour(tamer));
        this.addBehaviour(4, BehaviourInjector.getWanderBehaviour());
    }

    @Override
    public Animal copy() {
        return new Wolf();
    }

    /**
     * Applies burn damage to the Wolf.
     *
     * @param damage the amount of damage to be applied
     */
    @Override
    public void burn(int damage) {
        this.hurt(damage);
        System.out.println(this + " takes " + damage + " burn damage!");
    }

    /**
     * Applies frostbite damage to the wolf, reducing its warmth level.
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
     * Applies poison damage to the wolf.
     *
     * @param damage the amount of poison damage to apply
     */
    @Override
    public void poissonate(int damage){
        this.hurt(damage);
        System.out.println(this + " takes " + damage + " poisson damage!");
    }
}
