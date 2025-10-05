package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.ability.ItemAbility;
import game.action.AttackAction;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;
import game.injector.StatusInjector;
import game.interfaces.Coatable;
import game.interfaces.Coating;
import game.interfaces.Frostable;
import game.interfaces.Poissonable;
import java.util.List;

/** Bow: 5 dmg, 25% hit; melee via parent + ranged up to Manhattan distance 3. */
public class Bow extends GameWeaponItem implements Coatable {

    /** The coating currently applied to this bow, if any. */
    private Coating currentCoating;

    /** Duration (in turns) for poison effect. */
    private final int POISON_DURATION = 3;

    /** Damage dealt per turn by poison effect. */
    private final int POISON_DAMAGE = 10;

    /** Duration (in turns) for frostbite effect. */
    private final int FROSTBITE_DURATION = 3;

    /** Damage dealt per turn by frostbite effect. */
    private final int FROSTBITE_DAMAGE = 1;

    /** the attack range */
    private final int RANGE = 3;

    /**
     * Constructs a {@code Bow} with default properties:
     * 5 base damage, 100% hit chance, and a maximum range of 3 tiles.
     * <p>
     * The bow has no coating applied upon creation.
     */
    public Bow() {
        super("Bow", 'c', 5, "shoots", 25);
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
        ActionList actions = super.allowableActions(owner, map);
        Location here = map.locationOf(owner);
        if (here == null) return actions;

        List<Location> inRange = here.getNearbyLocations(RANGE);
        for (Location loc : inRange) {
            Actor target = loc.getActor();
            if (target == null || target == owner) continue;

            int dx = Math.abs(loc.x() - here.x());
            int dy = Math.abs(loc.y() - here.y());
            int manhattan = dx + dy;

            // Add ranged options for distance 2..3 (skip adjacent which parent already added)
            if (manhattan > 1 && manhattan <= RANGE) {
                actions.add(new AttackAction(target, loc.toString(), this));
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
        if (rand.nextInt(100) >= this.hitRate) {
            return attacker + " misses " + target + " with " + this;
        }

        // Deal damage
        target.hurt(this.damage);

        // Build result string (can be extended by subclasses)
        String result = String.format("%s %s %s for %d damage with %s",
                attacker, this.verb, target, this.damage, this);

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
     * Returns the current coating applied to this weapon.
     *
     * @return the current {@link Coating}, or {@code null} if none is applied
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
