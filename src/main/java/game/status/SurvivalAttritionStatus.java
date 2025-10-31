package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.attribute.Attribute;
import game.ground.Campfire;
import game.time.TimeManager;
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
 * @version 1.1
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
    private final int WARMTH_DECAY_DAY = 1;
    private final int WARMTH_DECAY_NIGHT = 2;

    /**
     * Warmth recovery bonus when near a campfire at night.
     */
    private final int CAMPFIRE_WARMTH_BONUS = 2;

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
    public SurvivalAttritionStatus(Actor actor) {
        this.actor = actor;
    }

    /**
     * Called each turn to update the status effects on the actor.
     * <p>
     * This method reduces the actor's hydration by {@link #HYDRATION_DECAY}.
     * It also reduces the actor's warmth by {@link #WARMTH_DECAY_DAY} or
     * {@link #WARMTH_DECAY_NIGHT}, unless the actor is near a {@link Campfire}
     * at night, which provides warmth recovery.
     * </p>
     *
     * @param gameEntity the entity affected by this status (typically the actor)
     * @param location   the current location of the entity on the map
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        // Always decrease hydration
        actor.modifyAttribute(Attribute.HYDRATION, ActorAttributeOperation.DECREASE, HYDRATION_DECAY);

        boolean isNight = TimeManager.getInstance().isNight();
        int warmthChange = isNight ? -WARMTH_DECAY_NIGHT : -WARMTH_DECAY_DAY;

        // Apply campfire warmth bonus at night
        if (isNight && isNearCampfire(location)) {
            //System.out.println(actor + " detected a campfire nearby!");
            warmthChange += CAMPFIRE_WARMTH_BONUS;
        }

        if (!actor.hasAbility(AbilityInjector.getColdResistant())) {
            if (warmthChange > 0)
                actor.modifyAttribute(Attribute.WARMTH, ActorAttributeOperation.INCREASE, warmthChange);
            else
                actor.modifyAttribute(Attribute.WARMTH, ActorAttributeOperation.DECREASE, -warmthChange);
        }
    }

    /**
     * Checks if the actor is near or on a campfire (3x3 radius check).
     *
     * @param location current actor location
     * @return true if a campfire is under or adjacent to the actor
     */
    private boolean isNearCampfire(Location location) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                int newX = location.x() + dx;
                int newY = location.y() + dy;

                if (newX >= 0 && newY >= 0
                        && newX < location.map().getXRange().max()
                        && newY < location.map().getYRange().max()) {
                    Location nearby = location.map().at(newX, newY);
                    if (nearby.getGround() instanceof Campfire) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Determines whether the status remains active.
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
        return "SurvivalAttritionStatus (reduces hydration 1 and warmth 1/2 per turn, +2 if near campfire at night)";
    }
}
