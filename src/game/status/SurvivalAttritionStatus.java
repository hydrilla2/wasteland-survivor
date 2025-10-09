package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.capabilities.Status;
import game.attribute.Attribute;
import game.injector.AbilityInjector;

/**
 * A {@link Status} that continuously decreases an {@link Actor}'s survival-related
 * attributes — specifically hydration and warmth — each turn.
 * <p>
 * This class simulates the natural attrition of a player's survival conditions
 * over time (e.g. thirst and cold exposure) within the game environment.
 * It is automatically applied to actors that should be affected by environmental
 * decay (typically the {@code Player}), ensuring that their resource levels
 * are reduced consistently each turn.
 * </p>
 *
 * @author NG MING JUN
 * @version 1.0
 * @since 2025-10-06
 */
public class SurvivalAttritionStatus implements Status {

    /**
     * The amount by which hydration decreases per turn.
     */
    private final int HYDRATION_DECAY = 1;

    /**
     * The amount by which warmth decreases per turn.
     */
    private final int WARMTH_DECAY = 1;

    /**
     * The actor affected by this status.
     */
    private Actor actor;

    /**
     * Constructs a new {@code SurvivalAttritionStatus} that applies
     * continuous hydration and warmth decay to the specified actor.
     *
     * @param actor the actor subject to this survival attrition effect
     */
    public SurvivalAttritionStatus(Actor actor){
        this.actor = actor;
    }

    /**
     * Called each turn to update the status effects on the actor.
     * <p>
     * This method reduces the actor's hydration by {@link #HYDRATION_DECAY}.
     * It also reduces the actor's warmth by {@link #WARMTH_DECAY}, unless
     * the actor has the {@code COLD_RESISTANT} ability.
     * </p>
     *
     * @param gameEntity the entity affected by this status (typically the actor)
     * @param location   the current location of the entity on the map
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if(!actor.hasAbility(AbilityInjector.getColdResistant())){
            actor.modifyAttribute(Attribute.WARMTH, ActorAttributeOperation.DECREASE, WARMTH_DECAY);
        }
        actor.modifyAttribute(Attribute.HYDRATION, ActorAttributeOperation.DECREASE, HYDRATION_DECAY);
        System.out.print("asda//////////////////////////////////////////////////////////////");
    }

    /**
     * Determines whether the status remains active.
     * <p>
     * This status is persistent and remains active until explicitly removed
     * by another system (e.g., upon death or environmental immunity).
     * </p>
     *
     * @return {@code true} always, since this effect is continuous
     */
    @Override
    public boolean isStatusActive() {
        return true;
    }

    /**
     * Returns a short description of this status, useful for debugging
     * or display in logs.
     *
     * @return a string summarising the effect of this status
     */
    @Override
    public String toString() {
        return "SurvivalAttritionStatus (reduces hydration 1 and warmth 1 each turn)";
    }
}
