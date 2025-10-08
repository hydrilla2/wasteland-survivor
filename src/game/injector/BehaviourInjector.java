package game.injector;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Ground;
import game.behaviour.*;
import game.ground.Fire;

/**
 * Utility class that provides factory methods to inject Behaviour instances.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-12
 */
public final class BehaviourInjector {

    /**
     * Private constructor to prevent instantiation.
     */
    private BehaviourInjector() {

    }

    /**
     * Returns a new AttackBehaviour.
     *
     * @return an instance of AttackBehaviour
     */
    public static Behaviour getAttackBehaviour(){
        return new AttackBehaviour();
    }

    /**
     * Returns a new WanderBehaviour.
     *
     * @return an instance of WanderBehaviour
     */
    public static Behaviour getWanderBehaviour(){
        return new WanderBehaviour();
    }

    /**
     * Returns a new FollowBehaviour.
     * @param actor the actor to follow
     * @return an instance of FollowBehaviour
     */
    public static Behaviour getFollowBehaviour(Actor actor){
        return new FollowBehaviour(actor);
    }

    /**
     * Returns a new GuardBehaviour.
     *
     * @return an instance of GuardBehaviour
     */
    public static Behaviour getGuardBehaviour() {
        return new GuardBehaviour();
    }

    /**
     * Returns a new CollectBehaviour.
     *
     * @return an instance of CollectBehaviour
     */
    public static Behaviour getCollectBehaviour() {
        return new CollectBehaviour();
    }

    /**
     * Returns a new ConsumeBehaviour.
     *
     * @return  an instance of ConsumeBehaviour
     */
    public static Behaviour getConsumeBehaviour() {
        return new ConsumeBehaviour();
    }

    /**
     * Creates a drain life behaviour.
     *
     * @param absorbHealthPoint the health points to absorb per action
     * @return a new DrainLifeBehaviour
     */
    public static Behaviour getDrainLifeBehaviour(int absorbHealthPoint){
        return new DrainLifeBehaviour(absorbHealthPoint);
    }

    /**
     * Creates a behaviour to create ground.
     *
     * @param ground the type of ground to create
     * @param action description of the action
     * @return a new CreateGroundBehaviour
     */
    public static Behaviour getCreateGroundBehaviour(Ground ground,String action){
        return new CreateGroundBehaviour(ground,action);
    }

    /**
     * Creates a behaviour to ignite surroundings on fire
     *
     * @param prototypeFire the fire to be ignited
     * @return a new IgniteSurroundingBehaviour
     */
    public static Behaviour getIgniteSurroundingBehaviour(Fire prototypeFire){
        return new IgniteSurroundingBehaviour(prototypeFire);
    }
}
