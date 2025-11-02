package game.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;

/**
 * Behaviour that allows an actor to drain health points from nearby actors
 * if it has the required ability.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-29
 */
public class DrainLifeBehaviour implements Behaviour {

    /** Amount of health to absorb from the target per successful action. */
    private int absorbHealthPoint;

    /**
     * Creates a DrainLifeBehaviour.
     *
     * @param absorbHealthPoint the amount of health to absorb per action
     */
    public DrainLifeBehaviour(int absorbHealthPoint){
        this.absorbHealthPoint = absorbHealthPoint;
    }

    /**
     * Generates an action to absorb health from adjacent actors if possible.
     *
     * @param actor the actor performing the behaviour
     * @param map the game map
     * @return the action to absorb health, or null if no valid targets or ability missing
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        if (actor.hasAbility(AbilityInjector.getAbsorbHealth())){
            for (Exit exits : map.locationOf(actor).getExits()) {
                if(map.isAnActorAt(exits.getDestination())){
                    Actor otherActor= exits.getDestination().getActor();
                    return ActionInjector.getAbsorbHealthAction(otherActor, absorbHealthPoint, exits.getName());
                }

            }
        }
        return null;
    }
}
