package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.interfaces.Consumable;

/**
 * An action handles the consumption of the actor
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-08
 */
public class ConsumeAction extends Action {

    /** The {@link Consumable} object relates to this action. */
    private final Consumable consumable;

    /**
     * Creates a new {@link ConsumeAction} for the given {@link Consumable} object.
     *
     * @param consumable the object providing consume function
     */
    public ConsumeAction(Consumable consumable) {
        this.consumable = consumable;
    }

    /**
     * Allow the actor to consume.
     *
     * The actor is not conscious when the consumable object has toxic and becomes unconscious.
     * If the consumable disappears then remove this consumable from the inventory of actor.
     *
     * @param actor the actor performs the consume action
     * @param map   the map contains the actor
     * @return a String describes the outcome of the action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String result = consumable.consumedBy(actor);
        Location here = map.locationOf(actor);

        if(consumable.isDisappear()){
            if (actor.getItemInventory().contains((Item) consumable)) {
                actor.removeItemFromInventory((Item) consumable);
            }
            else if (here.getItems().contains((Item) consumable)){
                here.removeItem((Item) consumable);
            }
        }
        if (!actor.isConscious())
            result += "\n" + actor.unconscious(map);
        return result;
    }

    /**
     * Returns a description of consume action to display in the menu.
     *
     * @param actor The actor performs the action.
     * @return a String that what consumable will be consumed
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " will consume " + consumable.getClass().getSimpleName();
    }
}
