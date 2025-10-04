package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.ability.Abilities;
import game.action.AttackAction;
import game.injector.AbilityInjector;
import game.injector.StatusInjector;
import game.interfaces.*;
import game.ability.Abilities;
import game.ability.ItemAbility;
import game.action.CoatingAction;
import game.injector.ActionInjector;
import game.interfaces.Coatable;
import game.status.BleedingStatus;
import game.status.Frostbite;
import game.status.Poissonate;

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

    private final int POISON_DURATION = 3;

    private final int POISON_DAMAGE = 10;

    private final int FROSTBITE_DURATION = 3;

    private final int FROSTBITE_DAMAGE = 1;

    private int CHANCE_TO_BLEEDING = 50;

    public Axe() {
        super("Axe", 'p', 15, "chops", 75);
        this.currentCoating = null;
    }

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
        if (!(rand.nextInt(100) <= chanceToHit())) {
            return attacker + " misses " + target + " with " + this;
        }

        target.hurt(damage);
        String result = String.format("%s %s %s for %d damage and causes bleeding!", attacker, verb(), target, damage);

        // 50% chance to cause bleeding
        if (rand.nextInt(100) < CHANCE_TO_BLEEDING) {
            target.addStatus(new BleedingStatus());
        }

        if(this.hasAbility(AbilityInjector.getPoison())){

            Location locationOfTarget = map.locationOf(target);
            Poissonable PoissonableTarget = locationOfTarget.getActorAs(Poissonable.class);
            target.addStatus(StatusInjector.getPoissonateStatus(PoissonableTarget,POISON_DURATION,POISON_DAMAGE));
        }

        if (this.hasAbility(AbilityInjector.getFrostbite()) && !target.hasAbility(AbilityInjector.getColdResistant())){
            Location locationOfTarget = map.locationOf(target);
            Frostable FrostableTarget =
                    locationOfTarget.getActorAs(Frostable.class);
            target.addStatus(StatusInjector.getFrostbiteStatus(FrostableTarget,FROSTBITE_DURATION,FROSTBITE_DAMAGE));
        }

        return result;
    }

    /**
     * Gets the current coating applied to this item.
     *
     * @return the current {@link Coating}
     */
    @Override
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
    @Override
    public void setCurrentCoating(Coating coating) {
        this.currentCoating = coating;
    }

    /**
     * Returns a string representation of this item.
     * If a coating is applied, its effect is included in the string.
     *
     * @return a string describing this item, including its coating if present
     */
    @Override
    public String toString() {
        if (currentCoating != null) {
            return super.toString() + " ( " +currentCoating.getAbility() + " effect"+
                    ")";
        }
        return super.toString();
    }
}
