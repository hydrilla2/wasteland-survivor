package game.item;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.ability.Abilities;
import game.action.CoatingAction;
import game.action.ConsumeAction;
import game.coating.Coating;

import static game.ability.Abilities.POISON;

/**
 * Yew Berry that kills the actor immediately
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-11
 */
public class YewBerry extends Fruit implements Coating {

    /**
     * Constructor
     */
    Abilities ability = Abilities.POISON;
    public YewBerry(){
        super("Yew Berry",'x',true,1);
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        return new ActionList(new ConsumeAction(this));
    }


    /**
     * Consumes the yew berry that kills the actor immediately.
     *
     * @param actor the actor consumes the yew berry
     * @return a description of the effect
     */
    @Override
    public String consumedBy(Actor actor) {
        this.decreaseRemainingUses();
        if(actor.hasStatistic(BaseAttributes.HEALTH))
            actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.UPDATE, 0);
        return actor + " eats " + this + " and fell unconscious";
    }

    @Override
    public Abilities getAbility(){
        return ability;
    }

    @Override
    public Item getItem(){
        return this;
    }

}
