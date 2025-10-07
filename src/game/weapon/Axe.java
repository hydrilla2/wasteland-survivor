package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.injector.StatusInjector;
import game.interfaces.*;
import game.ability.ItemAbility;
import game.injector.ActionInjector;

import java.util.List;

/**
 * Axe: 15 dmg, 75% hit rate; melee-only weapon with a 50% chance to inflict
 * <b>BleedingStatus</b> (10 dmg/turn for 2 turns, stackable).
 * <p>
 * Features:
 * <ul>
 *   <li><b>Damage:</b> 15 per hit</li>
 *   <li><b>Hit Chance:</b> 75%</li>
 *   <li><b>Status Effect:</b> 50% chance to cause Bleeding on Bleedable targets</li>
 *   <li><b>Range:</b> Melee (adjacent only)</li>
 *   <li><b>Special:</b> Can be coated with effects like snow for bonus behavior</li>
 * </ul>
 *
 * <p>This weapon extends {@link GameWeaponItem} and implements {@link Coatable}, allowing
 * it to interact with coating effects (e.g. Snow, Fire).</p>
 *
 * @author Farida
 * @version 2.0
 * @since 2025-09-29
 */
public class Axe extends GameWeaponItem implements Coatable {

    /** The coating currently applied to this axe, if any. */
    private Coating currentCoating;

    /** Probability (in %) that the axe will inflict bleeding. */
    private static final int CHANCE_TO_BLEEDING = 50;

    /** Bleeding damage per turn. */
    private static final int BLEED_DAMAGE = 10;

    /** Bleeding duration in turns. */
    private static final int BLEED_DURATION = 2;

    /**
     * Constructs a new {@code Axe} instance with predefined attributes:
     * 15 base damage, 75% hit chance, and a 50% chance to cause bleeding.
     */
    public Axe() {
        super("Axe", 'p', 15, "chops", 75);
        this.currentCoating = null;
    }

    /**
     * Adds an ability to this weapon (e.g., a coating effect).
     *
     * @param ability the {@link ItemAbility} to enable on this weapon
     */
    @Override
    public void addAbility(ItemAbility ability) {
        this.enableAbility(ability);
    }

    /**
     * Provides melee attack actions against adjacent actors and coating options.
     * <p>
     * This includes:
     * <ul>
     *   <li>Default melee attacks from {@link GameWeaponItem}</li>
     *   <li>Actions to apply coatings (from held or ground sources)</li>
     * </ul>
     *
     * @param owner the actor holding the axe
     * @param map   the current map
     * @return a list of allowable attack and coating actions
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);

        List<Coating> coatingItems = owner.getItemInventoryAs(Coating.class);
        for (Coating coatingItem : coatingItems) {
            actions.add(ActionInjector.getCoatingAction(this, coatingItem));
        }

        Coating groundSrc = map.locationOf(owner).getGroundAs(Coating.class);
        if (groundSrc != null) {
            actions.add(ActionInjector.getCoatingAction(this, groundSrc));
        }

        return actions;
    }

    /**
     * Executes an axe attack, with a chance to cause bleeding and apply coating effects.
     *
     * @param attacker the actor performing the attack
     * @param target   the actor being attacked
     * @param map      the map context
     * @return a description of the result of the attack
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        if (!(rand.nextInt(100) <= chanceToHit())) {
            return attacker + " misses " + target + " with " + this;
        }

        target.hurt(damage);
        String result = String.format("%s %s %s for %d damage", attacker, verb(), target, damage);

        // 50% chance to cause bleeding if target is Bleedable
        if (rand.nextInt(100) < CHANCE_TO_BLEEDING) {
            Bleedable bleedable = target.asCapability(Bleedable.class).orElse(null);
            if (bleedable != null) {
                target.addStatus(StatusInjector.getBleedingStatus(bleedable, BLEED_DAMAGE, BLEED_DURATION));
                result += " and causes bleeding!";
            }
        }

        // Apply coating effect if present
        if (currentCoating != null) {
            currentCoating.applyEffect(target, map);
        }

        return result;
    }

    /**
     * Returns the current coating applied to this item.
     *
     * @return the current {@link Coating} effect, or {@code null} if none
     */
    @Override
    public Coating getCurrentCoating() {
        return currentCoating;
    }

    /**
     * Removes a specific ability from this item (e.g., a coating effect).
     *
     * @param ability the {@link ItemAbility} to remove
     */
    @Override
    public void removeAbility(ItemAbility ability) {
        this.disableAbility(ability);
    }

    /**
     * Sets a new coating to this axe, replacing any existing one.
     *
     * @param coating the {@link Coating} to apply
     */
    @Override
    public void setCurrentCoating(Coating coating) {
        this.currentCoating = coating;
    }

    /**
     * Returns a readable string representation of this item.
     * Includes coating details if active.
     *
     * @return a string describing this item and its coating (if any)
     */
    @Override
    public String toString() {
        if (currentCoating != null) {
            return super.toString() + " (" + currentCoating.getAbility() + " effect)";
        }
        return super.toString();
    }
}
