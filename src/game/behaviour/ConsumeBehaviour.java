package game.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.injector.ActionInjector;
import game.interfaces.Consumable;

public class ConsumeBehaviour implements Behaviour {

    public Action generateAction(Actor actor, GameMap map) {
        Location current = map.locationOf(actor);

        for (Consumable consumable : current.getItemsAs(Consumable.class)) {
            return ActionInjector.getConsumeAction(consumable);
        }

        return null;
    }
}
