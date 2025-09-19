package game.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;

/**
 * A behaviour that makes an Actor guard its surroundings by attacking nearby hostile actors.
 *
 * Most of the code refer to the edu.monash.fit2099.demo.forest.AttackAction provided by Monash University.
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class GuardBehaviour implements Behaviour {

    /**
     * Generates an attack action against any hostile who is hostile to player
     *
     * @param actor the actor performs the guarding behaviour
     * @param map the game map contains the actor
     * @return an attack action if a valid target is adjacent, otherwise null
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        for (Exit exits : map.locationOf(actor).getExits()) {
            if(map.isAnActorAt(exits.getDestination())){
                Actor otherActor= exits.getDestination().getActor();
                if (otherActor.hasAbility(AbilityInjector.getHostileToPlayer()) && otherActor.hasAbility(AbilityInjector.getCanBeAttacked())) {
                    return ActionInjector.getAttackAction(otherActor, exits.getName());
                }
            }

        }
        return null;
    }
}
