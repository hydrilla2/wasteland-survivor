package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.ability.ItemAbility;
import game.action.BowAttackAction;
import game.interfaces.Coating;
import game.interfaces.Coatable;
import game.injector.ActionInjector;
import java.util.List;

/**
 * Bow — a ranged weapon defined in Assignment 2 REQ3.
 * <p>
 * Characteristics:
 * <ul>
 *   <li><b>Base Damage:</b> 5</li>
 *   <li><b>Hit Chance:</b> 25%</li>
 *   <li><b>Range:</b> up to 3 tiles</li>
 *   <li>Allows the wielder to attack actors within range using a custom ranged action.</li>
 * </ul>
 * <p>
 * This weapon trades higher accuracy and damage for the ability to strike safely at a distance.
 *
 */
public class Bow extends GameWeaponItem implements Coatable {

    private static final int RANGE = 3;

    private Coating currentCoating;

    public Bow() {
        super("Bow", 'c', 5, "shoots", 25);
        this.currentCoating = null;
    }

    @Override
    public void addAbility(ItemAbility ability){
        this.enableAbility(ability);
    }

    /**
     * Provides ranged attack actions for valid targets within the bow's effective range.
     *
     * @param owner the actor holding the bow
     * @param map   the map used to compute nearby targets
     * @return a list of actions for ranged attacks
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        Location here = map.locationOf(owner);
        List<Location> inRange = here.getNearbyLocations(RANGE);
        for (Location loc : inRange) {
            Actor target = loc.getActor();
            if (target != null && target != owner) {
                actions.add(new BowAttackAction(target, "at range", this, RANGE));
            }
        }
        List<Coating> coatingItems = owner.getItemInventoryAs(Coating.class);
        for(Coating coatingItem: coatingItems){
            actions.add(ActionInjector.getCoatingAction(this, coatingItem));
        }

        Coating groundSrc = map.locationOf(owner).getGroundAs(Coating.class);
        if (groundSrc != null) {
            actions.add(ActionInjector.getCoatingAction(this, groundSrc));
        }

        return actions;
    }

    /**
     * Gets the current coating applied to this item.
     *
     * @return the current {@link Coating}
     */
    public Coating getCurrentCoating() {
        return currentCoating;
    }

    /**
     * Removes the specified ability from this item.
     *
     * @param ability the {@link ItemAbility} to remove
     */
    @Override
    public void removeAbility(ItemAbility ability) {
        this.disableAbility(ability);
    }

    /**
     * Sets the current coating of this item.
     *
     * @param coating the {@link Coating} to apply
     */
    public void setCurrentCoating(Coating coating) {
        this.currentCoating = coating;
    }

    /**
     * Returns a string representation of this item.
     * If a coating is applied, its effect is included in the string.
     *
     * @return a string describing this item, including its coating if present
     */
    public String toString() {
        if (currentCoating != null) {
            return super.toString() + " (" + currentCoating.getAbility() + " effect" +")";
        }
        return super.toString();
    }
}
