package game.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;

/**
 * A behaviour that makes an Actor collect its surroundings items that can be eaten.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class CollectBehaviour implements Behaviour {

    /**
     * Generates a collect action that collects the items that can be eaten.
     *
     * @param actor the actor performs the guarding behaviour
     * @param map the game map contains the actor
     * @return an attack action if a valid target is adjacent, otherwise null
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        Location current = map.locationOf(actor);
        ActionList actions = new ActionList();

        for (Item item : current.getItems()) {
            if (item.hasAbility(AbilityInjector.getCanBeEaten())) { // filter fruits
                actions.add(ActionInjector.getPickUpAction(item));
            }
        }

        if (actions.size() > 0) {
            return ActionInjector.getCollectAction(actions);
        }
        return null;
    }

}
