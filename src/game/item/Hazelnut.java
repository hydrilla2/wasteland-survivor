package game.item;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;

/**
 * Hazelnut that increases the maximum of HP of the actor
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-11
 */
public class Hazelnut extends Fruit {

    /**
     * The increasing HP provided by hazelnut
     */
    public static final int INCREASE_MAX_HEALTH_POINT = 1;

    /**
     * Constructor
     */
    public Hazelnut(){
        super("Hazelnut",'n',true,1);
    }

    /**
     * Consumes the hazelnut, increasing the maximum HP.
     *
     * If the consumable disappears then remove this consumable from the inventory of actor.
     * @param actor the actor consumes the hazelnut
     * @return a description of the effect
     */
    @Override
    public String consumedBy(Actor actor) {
        this.decreaseRemainingUses();
        if(actor.hasStatistic(BaseAttributes.HEALTH))
            actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.UPDATE, actor.getMaximumAttribute(BaseAttributes.HEALTH)+INCREASE_MAX_HEALTH_POINT);
        if(this.isDisappear()){
            actor.removeItemFromInventory(this);
        }
        return actor + " eats " + this + " and increase the maximum health by 1";
    }

}
