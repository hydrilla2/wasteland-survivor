package game.item;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.items.Item;
import game.attribute.Attribute;

/**
 * Apple that restores health and hydration when consumed.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-11
 */
public class Apple extends Fruit {

    /**
     * The healing point that provided by apple
     */
    public static final int HEAL_POINT = 3;
    /**
     * The restoring hydration point provided by apple
     */
    public static final int INCREASE_HYDRATION_POINT = 2;

    /**
     * Constructor
     */
    public Apple(){
        super("Apple", 'a', true, 1);
    }

    /**
     * Consumes the apple, restoring health and hydration to the actor.
     *
     * If the consumable disappears then remove this consumable from the inventory of actor.
     *
     * @param actor the actor consumes the apple
     * @return a description of the effect
     */
    @Override
    public String consumedBy(Actor actor) {
        this.decreaseRemainingUses();
        if (actor.hasStatistic(BaseAttributes.HEALTH))
            actor.heal(HEAL_POINT);
        if (actor.hasStatistic(Attribute.HYDRATION))
            actor.modifyAttribute(Attribute.HYDRATION, ActorAttributeOperation.INCREASE, INCREASE_HYDRATION_POINT);
        if(this.isDisappear()){
            actor.removeItemFromInventory(this);
        }
        return actor + " eats " + this + " and heals 3 health points, increasing hydration by 2.";
    }
}
