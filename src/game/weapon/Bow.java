package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.ability.ItemAbility;
import game.injector.ActionInjector;
import game.interfaces.Coatable;
import game.interfaces.Coating;
import java.util.List;


/**
 * A ranged weapon that enables both short-distance combat and coating-based enhancements.
 * <p>
 * The {@code Bow} is a versatile weapon designed to perform ranged attacks up to a
 * Manhattan distance of 3 tiles. It deals moderate base damage (5 HP) with a 100% hit rate
 * and can be enhanced using environmental or item-based {@link Coating} effects such as
 * {@code Snow} or {@code Yewberry}.
 * </p>
 * The bow integrates with the {@link Coatable} interface, allowing temporary elemental or
 * poisonous enhancements that modify its behavior when attacking. This design ensures
 * extensibility and clean separation between weapon logic and coating effect management,
 * supporting the Open–Closed Principle (OCP).
 *
 * @author Farida Aiad
 * @version 1.0
 * @since 2025-10-3
 */public class Bow extends GameWeaponItem implements Coatable {

    /** The coating currently applied to this bow, if any. */
    private Coating currentCoating;

    /** the attack range */
    private final int RANGE = 3;

    /**
     * Constructs a {@code Bow} with fixed damage, hit rate, and range values.
     */
    public Bow() {
        super("Bow", 'c', 5, "shoots", 100);
        this.currentCoating = null;
    }

    /**
     * Enables a specified ability (such as coating effects) on this weapon.
     *
     * @param ability the {@link ItemAbility} to enable
     */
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
        ActionList actions = new ActionList();
        Location here = map.locationOf(owner);

        List<Location> inRange = here.getNearbyLocations(RANGE);
        for (Location loc : inRange) {
            Actor target = loc.getActor();
            if (target == null || target == owner) continue;
            actions.add(ActionInjector.getAttackAction(target, loc.toString(), this));

        }

        List<Coating> coatingItems = owner.getItemInventoryAs(Coating.class);
        for(Coating coatingItem: coatingItems){
            if(!isCoatingSame(coatingItem)){
                actions.add(ActionInjector.getCoatingAction(this, coatingItem));
            }
        }

        Coating groundSrc = map.locationOf(owner).getGroundAs(Coating.class);
        if (groundSrc != null && !isCoatingSame(groundSrc)) {
            actions.add(ActionInjector.getCoatingAction(this, groundSrc));
        }

        return actions;
    }

    /**
     * Executes a bow attack and applies any relevant coating-based effects.
     * <p>
     * The attack always succeeds based on the bow's hit chance (100%),
     * dealing 5 base damage and possibly inflicting additional effects
     *
     * * @param attacker the {@link Actor} performing the attack
     * @param target   the {@link Actor} being attacked
     * @param map      the {@link GameMap} context
     * @return a description of the attack result
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        if(!this.isHit()) {
            return attacker + " misses " + target + " with " + this;
        }

        // Deal damage
        target.hurt(this.damage);

        // Build result string (can be extended by subclasses)
        String result = String.format("%s %s %s for %d damage with %s",
                attacker, this.verb, target, this.damage, this);

        if (hasCoating()) {
            currentCoating.applyEffect(target, map);
        }

        return result;
    }

    /**
     * Check if there is coating applied to this weapon.
     *
     * @return true if there is coating applied to this weapon,
     *          false otherwise
     */
    @Override
    public boolean hasCoating() {
        return currentCoating != null;
    }

    /**
     * Removes the specified ability from this item.
     */
    @Override
    public void removeAbility() {
        this.disableAbility(currentCoating.getAbility());
    }

    /**
     * Sets the current coating of this item.
     *
     * @param coating the {@link Coating} to apply
     */
    @Override
    public void setCurrentCoating(Coating coating) {
        this.currentCoating = coating;
    }

    /**
     * Check if the weapon is currently coated with the same Coating source
     *
     * @param coating the current {@link Coating}
     * @return  true if the weapon is currently coated with the same Coating
     *          source,
     *          false otherwise
     */
    public boolean isCoatingSame(Coating coating){
        if (currentCoating == null || coating == null){
            return false;
        }
        return currentCoating.getClass().equals(coating.getClass());
    }

    /**
     * Returns a string representation of this item.
     * If a coating is applied, its effect is included in the string.
     *
     * @return a string describing this item, including its coating if present
     */
    @Override
    public String toString() {
        if (hasCoating()) {
            return super.toString() + " (" +currentCoating.getAbility() + " effect"+
                    ")";
        }
        return super.toString();
}

}
