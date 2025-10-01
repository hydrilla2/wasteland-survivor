package game.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;

public class IgniteBehaviour implements Behaviour {

    /**
     * Returns an AttackAction to attack the player, if possible.
     * If no attack is possible, returns null.
     *
     * @param actor the Actor enacting the behaviour
     * @param map   the map that actor is currently on
     * @return an Action, or null if no MoveAction is possible
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        for (Exit exits : map.locationOf(actor).getExits()) {
            if(map.isAnActorAt(exits.getDestination())){
                Actor otherActor= exits.getDestination().getActor();
                if (otherActor.hasAbility(AbilityInjector.getCanBeAttacked())) {
                    return ActionInjector.getAttackAction(otherActor, exits.getName());
                }
            }

        }
        return null;
    }
}
