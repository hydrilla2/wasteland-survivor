package game.zombies;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.NonPlayerActor;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;
import game.injector.BehaviourInjector;

/**
 * Abstract class for zombies in the game.
 * <p>
 * Zombies use behaviours to generate the actions in each turn,
 * and can be attacked by actors with the {@code CAN_ATTACK} ability,
 * where zombie will also inflict infection status once they attack the target
 *
 * @author Tan Le Han
 * @version 3.0
 * @since 2025-10-21
 */
public abstract class Zombie extends NonPlayerActor {

    /** Minimum health thresholds before the animal becomes unconscious. */
    public static final int MIN_HEALTH = 0;

    /**
     * The constructor of the zombie class.
     *
     * @param name        the name of the Actor
     * @param displayChar the character that will represent the Actor in the
     *                    display
     * @param hitPoints   the Actor's starting hit points
     */
    public Zombie(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.enableAbility(AbilityInjector.getCanAttack());
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.enableAbility(AbilityInjector.getHostileToPlayer());
        this.addBehaviour(2, BehaviourInjector.getAttackBehaviour());
        this.addBehaviour(3, BehaviourInjector.getWanderBehaviour());
    }

    /**
     * Returns a list of actions that another actor can perform on this actor.
     * If the other actor can attack, an AttackAction will be added.
     *
     * @param otherActor the actor interacts with this actor
     * @param direction  the direction of the other actor relative to this actor
     * @param map        the game map where this interaction occurs
     * @return an ActionList contains all possible actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map){
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if(otherActor.hasAbility(AbilityInjector.getCanAttack())){
            actions.add(ActionInjector.getAttackAction(this, direction));
        }
        return actions;
    }
}
