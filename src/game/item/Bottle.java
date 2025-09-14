package game.item;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attribute.Attribute;
import game.action.ConsumeAction;
import game.injector.ActionInjector;
import game.interfaces.Consumable;

/**
 * A class that implemented Consumable that can be consumed by an actor to
 * restore the hydration level of actor up to a limited times.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-08
 */
public class Bottle extends Item implements Consumable {

    /** Remaining number of drinks available. */
    private int drinkLimit;

    /**
     * Constructor
     *
     * Creates a new Bottle class with a fixed limit.
     */
    public Bottle() {
        super("Bottle", 'o', true);
        this.drinkLimit = 5;
    }

    /**
     * Provides actions available to the owner of the bottle.
     *
     * If the bottle is still consumable, a {@link ConsumeAction} is returned.
     *
     *
     * @param owner the actor has the bottle
     * @param map   the game map
     * @return an {@link ActionList} contains consume actions if not overlimit
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        if(this.canBeConsumed())
            return new ActionList(ActionInjector.getConsumeAction(this));
        return new ActionList();
    }

    /**
     * Checks if the bottle can still be consumed or not.
     *
     * @return true if drinks remain, false otherwise
     */
    @Override
    public boolean canBeConsumed() {
        return drinkLimit > 0;
    }

    /**
     * Consumes one drink from the bottle, increasing the actor's hydration.
     *
     * @param actor the actor consumes the bottle
     * @return a message describes the consumption and remaining times
     */
    @Override
    public String consumedBy(Actor actor) {
        drinkLimit -= 1;
        int amount = 4;
        actor.modifyAttribute(Attribute.HYDRATION, ActorAttributeOperation.INCREASE,amount);
        return this.getClass().getSimpleName() + " is drunk by " + actor
                + " and it increases the hydration by " + amount
                + " and remain " + drinkLimit + " times to drink";
    }

    /**
     * Check the consumable will disappear or not after consuming in a specific time.
     *
     * @return true if disappear else false
     */
    @Override
    public boolean isDisappear() {
        return false;
    }
}
