package game.behaviour;

import game.ability.Abilities;
import game.action.AttackAction;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * A Behaviour that allows an actor attack nearby actors who can be attacked.
 *
 * Most of the exit-checking logic were adapted from edu.monash.fit2099.demo.forest.WanderBehaviour which the author is
 * Riordan D. Alfredo
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class AttackBehaviour implements Behaviour {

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
                if (otherActor.hasAbility(Abilities.CAN_BE_ATTACKED)) {
                    return new AttackAction(otherActor, exits.getName());
                }
            }

        }
        return null;
    }
}
