package game.item;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.ability.ItemAbility;
import game.action.ConsumeAction;
import game.interfaces.Consumable;

/**
 * An abstract class representing consumable fruits in the game.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-11
 *
 */
public abstract class Fruit extends Item implements Consumable {

    /**
     * how many times the fruit can be consumed
     */
    private int remainingUses;

    /**
     * Constructor for a Fruit.
     *
     * @param name           the name of the fruit
     * @param displayChar    the character to display on the map
     * @param portable       the fruit can be picked up or not
     * @param remainingUses  the times of the fruit can be consumed
     */
    public Fruit(String name, char displayChar, boolean portable, int remainingUses){
        super(name, displayChar, portable);
        this.remainingUses = remainingUses;
        this.enableAbility(ItemAbility.CAN_BE_EATEN);
    }

    /**
     * Provides a ConsumeAction so that actors can eat the fruit.
     *
     * @param owner the actor that owns the fruit
     * @param map   the map the actor is currently on
     * @return an ActionList containing a ConsumeAction for this fruit
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        return new ActionList(new ConsumeAction(this));
    }

    /**
     * Shows the fruit can be consumed.
     *
     * @return true since all fruits are consumable
     */
    @Override
    public boolean canBeConsumed() {
        return true;
    }

    /**
     * Decreases the remaining uses of this fruit by one.
     */
    public void decreaseRemainingUses(){
        remainingUses--;
    }

    /**
     * Checks if the fruit has been consumed and should disappear or not.
     *
     * @return true if remainingUses reaches zero, false otherwise
     */
    @Override
    public boolean isDisappear() {
        return remainingUses == 0;
    }
}
