package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.ArrayList;
import java.util.List;

/**
 * Allowing a predator (a tamed animal) to deliver
 * all items from its inventory to its owner (the player).
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-12
 */
public class DeliverAction extends Action {

    /**
     * The predator (tamed animal) that holds the items.
     */
    private final Actor predator;

    /**
     * The owner (player) who will receive the delivered items.
     */
    private final Actor owner;

    /**
     * Constructors
     *
     * @param predator the tamed animal that will deliver items
     * @param owner    the player receives the items
     */
    public DeliverAction(Actor predator, Actor owner) {
        this.predator = predator;
        this.owner = owner;
    }

    /**
     * Transfers all items from the predator's inventory to the owner's inventory.
     *
     * @param actor the actor performs this action
     * @param map   the game map where this action is performed
     * @return a description of the result of this action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        // actor is the player who triggered this
        if (predator.getItemInventory().isEmpty()) {
            return predator + " has nothing to deliver.";
        }

        List<Item> itemsToDeliver = new ArrayList<>(predator.getItemInventory());
        for (Item item : itemsToDeliver) {
            predator.removeItemFromInventory(item);
            owner.addItemToInventory(item);
        }

        return predator + " delivers items to " + owner + ".";
    }

    /**
     * Describes this action in the menu.
     *
     * @param actor the actor performs the action
     * @return a string describes this action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " accepts all fruits from " + predator;
    }
}
