package game.animal;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import game.ability.Abilities;
import game.attribute.Attribute;
import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.interfaces.Frostable;
import game.interfaces.Poissonable;

/**
 * A deer can be attacked and wanders around.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class Deer extends Animal implements Frostable, Poissonable {

    /**
     * Creates a Deer with default HP and wandering behaviour.
     */
    public Deer() {
        super("Deer", 'd', 50,0.8);
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.enableAbility(AbilityInjector.getCanBeSpawn());
        this.addBehaviour(2, BehaviourInjector.getWanderBehaviour());
        this.addNewStatistic(Attribute.WARMTH,new BaseActorAttribute(10));
        this.addNewStatistic(Attribute.HYDRATION, new BaseActorAttribute(30));
    }

    /**
     * Adds new behaviour to the animal based on the priority when be tamed.
     * Deer can collect,follow and wander
     *
     * @param tamer the actor that tame the animal successfully
     */
    @Override
    public void addNewBehaviour(Actor tamer) {
        this.addBehaviour(1, BehaviourInjector.getCollectBehaviour());
        this.addBehaviour(2, BehaviourInjector.getFollowBehaviour(tamer));
        this.addBehaviour(3, BehaviourInjector.getWanderBehaviour());
    }

    /**
     * Creates a copy of this deer.
     *
     * @return a new {@link Deer} instance
     */
    @Override
    public Animal copy(){
        return new Deer();
    }

    /**
     * Applies frostbite damage to the deer, reducing its warmth level.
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
     * Applies poison damage to the deer.
     *
     * @param damage the amount of poison damage to apply
     */
    @Override
    public void poissonate(int damage){
        this.hurt(damage);
        System.out.println(this + " takes " + damage + " poisson damage!");
    }
}