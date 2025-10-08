package game.item;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.ability.ItemAbility;
import game.injector.AbilityInjector;
import game.injector.StatusInjector;
import game.interfaces.Coating;
import game.interfaces.Frostable;
import game.interfaces.Poissonable;


/**
 * Yew Berry that kills the actor immediately
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-11
 */
public class YewBerry extends Fruit implements Coating{

    /** Duration (in turns) for poison effect. */
    private final int POISON_DURATION = 3;

    /** Damage dealt per turn by poison effect. */
    private final int POISON_DAMAGE = 10;

    /** The poisoning ability associated with the Yew Berry. */
    ItemAbility ability = AbilityInjector.getPoison();

    /**
     * Constructor
     */
    public YewBerry(){
        super("Yew Berry",'x',true,1);
    }

    /**
     * Handles logic when the Yew Berry is used as a coating.
     * <p>
     * Once coated, the berry is removed from the actor's inventory.
     * </p>
     *
     * @param actor the actor applying the coating
     */
    @Override
    public void coated(Actor actor) {
        actor.removeItemFromInventory(this);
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

    /**
     * Gets the poisoning ability granted by the Yew Berry.
     *
     * @return the {@link ItemAbility} representing the poison effect
     */
    @Override
    public ItemAbility getAbility(){
        return ability;
    }

    /**
     * Applies the poison effect to the target actor when the coating is active.
     *
     * @param target the {@link Actor} being poisoned
     * @param map    the {@link GameMap} containing the target
     */
    @Override
    public void applyEffect(Actor target, GameMap map) {
        Location locationOfTarget = map.locationOf(target);
        Poissonable PoissonableTarget = locationOfTarget.getActorAs(Poissonable.class);
        target.addStatus(StatusInjector.getPoissonateStatus(PoissonableTarget,POISON_DURATION,POISON_DAMAGE));
    }
}
