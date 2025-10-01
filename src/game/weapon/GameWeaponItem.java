package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.ability.Abilities;
import game.interfaces.Coatable;

/**
 * Base class for all custom weapon items in the game.
 * <p>
 * Extends {@link Item} so weapons can be placed on the ground and picked up,
 * and implements {@link Weapon} so they can be used in combat.
 * <p>
 * Stores weapon attributes:
 * <ul>
 *   <li><b>damage</b>: how much damage the weapon inflicts on hit</li>
 *   <li><b>verb</b>: the action word used in combat logs (e.g. "slashes")</li>
 *   <li><b>hitRate</b>: chance to hit (0–100)</li>
 * </ul>
 *
 * Subclasses (e.g., Axe, Torch, Bow) define specific effects on hit.
 *
 */
public abstract class GameWeaponItem extends Item implements Weapon, Coatable {

    private final int damage;
    private final String verb;
    private final int hitRate;

    /**
     * Creates a new weapon item with given stats.
     *
     * @param name        the name of the weapon
     * @param displayChar the character used to represent the weapon on the map
     * @param damage      base damage dealt by the weapon
     * @param verb        the verb describing its attack (e.g. "slashes", "burns")
     * @param hitRate     chance to hit (0–100)
     */
    public GameWeaponItem(String name, char displayChar, int damage, String verb, int hitRate) {
        super(name, displayChar, true);
        this.damage = damage;
        this.verb = verb;
        this.hitRate = hitRate;
    }

    /**
     * Adds an explicit pick-up action when the weapon is on the ground.
     *
     * @param location the current location of this weapon
     * @return list of allowable actions at this location
     */
    @Override
    public ActionList allowableActions(Location location) {
        ActionList list = super.allowableActions(location);
        // Provide an explicit pick up action when the actor stands on this item
        list.add(game.injector.ActionInjector.getPickUpAction(this));
        return list;
    }

    /**
     * Returns allowable actions when the weapon is in an actor's inventory.
     *
     * @param owner the actor holding this weapon
     * @param map   the current map
     * @return list of allowable actions for this weapon
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        return super.allowableActions(owner, map);
    }

    /**
     * Executes an attack using this weapon.
     *
     * @param attacker the actor performing the attack
     * @param target   the actor being attacked
     * @param map      the current game map
     * @return a string describing the attack result
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        java.util.Random rand = new java.util.Random();
        if (rand.nextInt(100) >= this.hitRate) {
            return attacker + " misses " + target + " with " + this;
        }
        target.hurt(this.damage);
        return String.format("%s %s %s for %d damage", attacker, this.verb, target, this.damage);
    }

    public abstract void addAbility(Abilities ability);

    /** @return base damage of this weapon */
    public int damage() { return this.damage; }

    /** @return attack verb used for combat log */
    public String verb() { return this.verb; }

    /** @return hit rate of this weapon (0–100) */
    public int chanceToHit() { return this.hitRate; }
}
