package game.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.injector.ActionInjector;
import game.interfaces.Consumable;

/**
 * A Behaviour that allows an Actor to consume items in its current location
 * if they are Consumable.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-09-20
 */
public class ConsumeBehaviour implements Behaviour {

    /**
     * Generates a consume action for the given actor if a Consumable item is
     * available at its current location.
     *
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return  an Action that allows the actor to consume the item,
     *          null if no consumable is present
     */
    public Action generateAction(Actor actor, GameMap map) {
        Location current = map.locationOf(actor);

        for (Consumable consumable : current.getItemsAs(Consumable.class)) {
            return ActionInjector.getConsumeAction(consumable);
        }

        return null;
    }
}
