package game.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;

/**
 * A behaviour that makes an Actor ignite its surroundings.
 *
 * @author Tan Le Han
 * @version 1.0
 * @since 2025-10-03
 */
public class IgniteSurroundingBehaviour implements Behaviour {

    /** Number of turns the ignited fire exits on the map. */
    private final int fireExistTurn;

    /** The damage value of ignited fire. */
    private final int fireBurningDamage;

    /** The damage per turn while burning. */
    private final int fireBurningTurn;

    public IgniteSurroundingBehaviour(int fireExistTurn, int fireBurningDamage, int fireBurningTurn) {
        this.fireExistTurn = fireExistTurn;
        this.fireBurningDamage = fireBurningDamage;
        this.fireBurningTurn = fireBurningTurn;
    }

    /**
     * Returns an IgniteSurroundingAction to ignite the surroundings,
     * if the actor has the ability CanIgnite Surrounding,
     * otherwise returns null.
     *
     * @param actor the Actor enacting the ignite surrounding behaviour
     * @param map   the map that actor is currently on
     * @return an Action, or null if the actor do not have the ability
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        if (actor.hasAbility(AbilityInjector.getCanIgniteSurrounding())){
            return ActionInjector.getIgniteSurroundingAction(fireExistTurn, fireBurningDamage, fireBurningTurn);
        }

        return null;
    }
}
