package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.ability.Abilities;
import game.interfaces.Coatable;
import game.ability.Abilities;
import game.ability.ItemAbility;
import game.action.CoatingAction;
import game.injector.ActionInjector;
import game.interfaces.Coatable;
import game.interfaces.Coating;
import game.status.BleedingStatus;

import java.util.List;
import java.util.Random;

/**
 * Axe — a melee weapon defined in Assignment 2 REQ3.
 * <p>
 * Characteristics:
 * <ul>
 *   <li><b>Base Damage:</b> 15</li>
 *   <li><b>Hit Chance:</b> 75%</li>
 *   <li><b>Bleed Effect:</b> 50% chance to inflict {@link BleedingStatus},
 *       causing 10 damage per turn for 2 turns (stackable)</li>
 *   <li>Can only target adjacent actors</li>
 * </ul>
 * <p>
 * This weapon prioritises strong damage with a chance of applying a bleed effect.
 *
 */
public class Axe extends GameWeaponItem implements Coatable{

    private Coating currentCoating;

    public Axe() {
        super("Axe", 'p', 15, "chops", 75);
        this.currentCoating = null;
    }

    public void addAbility(ItemAbility ability){
        this.enableAbility(ability);
    }

    /**
     * Provides melee attack actions against adjacent actors.
     *
     * @param owner the actor holding the axe
     * @param map   the current map
     * @return a list of allowable attack actions
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        Location here = map.locationOf(owner);
        for (Exit exit : here.getExits()) {
            Actor target = exit.getDestination().getActor();
            if (target != null && target != owner) {
                actions.add(new game.action.AxeAttackAction(target, exit.getName(), this));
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
     * Executes an axe attack, with a chance to cause bleeding.
     *
     * @param attacker the actor performing the attack
     * @param target   the actor being attacked
     * @param map      the map context
     * @return a description of the result of the attack
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        Random rand = new Random();
        if (!(rand.nextInt(100) <= chanceToHit())) {
            return attacker + " misses " + target + " with " + this;
        }

        int damage = damage();
        target.hurt(damage);

        // 50% chance to cause bleeding
        if (rand.nextInt(100) < 50) {
            target.addStatus(new BleedingStatus());
            return String.format("%s %s %s for %d damage and causes bleeding!", attacker, verb(), target, damage);
        }

        return String.format("%s %s %s for %d damage with %s", attacker, verb(), target, damage, this);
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
            return super.toString() + " ( " +currentCoating.getAbility() + " effect"+
                    ")";
        }
        return super.toString();
    }
}
