package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.injector.StatusInjector;
import game.interfaces.*;
import game.ability.ItemAbility;
import game.injector.ActionInjector;
import game.status.BleedingStatus;

import java.util.List;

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
 *  * @author Farida Aiad
 *  * @version 1.0
 *  * @since 2025-10-3
 */
public class Axe extends GameWeaponItem implements Coatable{

    /** The coating currently applied to this axe, if any. */
    private Coating currentCoating;

    /** Probability (in %) that the axe will inflict bleeding. */
    private int CHANCE_TO_BLEEDING = 50;

    /** Damage dealt per tick when bleeding is inflicted. */
    private final int BLEEDING_DAMAGE_PER_TURN = 10;

    /** Number of turns the bleeding effect lasts. */
    private final int BLEEDING_DURATION = 2;


    /**
     * Constructs a new {@code Axe} instance with predefined attributes:
     * 15 base damage, 75% hit chance, and a 50% chance to cause bleeding.
     * <p>
     * Initially, the axe has no coating applied.
     */
    public Axe() {
        super("Axe", 'p', 15, "chops", 75);
        this.currentCoating = null;
    }

    /**
     * Adds an ability to this weapon (e.g., a coating effect such as poison or frostbite).
     *
     * @param ability the {@link ItemAbility} to enable on this weapon
     */
    @Override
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
     * Executes an axe attack, with a chance to cause bleeding.
     * If there is a coating, its coating effect is applied.
     *
     * @param attacker the actor performing the attack
     * @param target   the actor being attacked
     * @param map      the map context
     * @return a description of the result of the attack
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        if (!this.isHit()) {
            return attacker + " misses " + target + " with " + this;
        }

        target.hurt(damage);
        String result = String.format("%s %s %s for %d damage ", attacker, verb(), target, damage);

        // 50% chance to cause bleeding
        Bleedable bleedable = target.asCapability(Bleedable.class).orElse(null);
        if (this.isBled(bleedable)) {
            target.addStatus(StatusInjector.getBleedingStatus(bleedable,BLEEDING_DAMAGE_PER_TURN,BLEEDING_DURATION));
        }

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
     *return true if the weapon meets the probability to hit the bleeding effect
     *
     * @return boolean
     */
    public boolean isBled(Bleedable bleedable){
        return bleedable != null &&
                rand.nextInt(100) <= CHANCE_TO_BLEEDING;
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
