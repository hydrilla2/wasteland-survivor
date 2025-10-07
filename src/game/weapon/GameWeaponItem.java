package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.action.AttackAction;
import java.util.Random;

/**
 * Base class for all weapon items in the game.
 * Provides standard attack functionality and action generation.
 * Child classes inherit these behaviors unless they override them.
 *
 * @author FARIDA
 * @version 4.0
 * @since 2025-09-10
 */
public abstract class GameWeaponItem extends Item implements Weapon {

    /** Base damage dealt by this weapon */
    protected final int damage;

    /** Verb describing the attack action (e.g., "slashes", "burns") */
    protected final String verb;

    /** Hit rate as a percentage (0-100) */
    protected final int hitRate;

    /** Shared random number generator for hit calculations. */
    protected final Random rand = new java.util.Random();

    /**
     * Constructs a weapon with specified stats.
     *
     * @param name        weapon name displayed to player
     * @param displayChar character shown on map
     * @param damage      base damage value
     * @param verb        attack verb for combat messages
     * @param hitRate     chance to hit (0-100)
     */
    public GameWeaponItem(String name, char displayChar, int damage, String verb, int hitRate) {
        super(name, displayChar, true);
        this.damage = damage;
        this.verb = verb;
        this.hitRate = hitRate;
    }

    /**
     * Provides attack actions for adjacent actors when weapon is held in inventory.
     * Called by Player.getInventoryActions() each turn.
     *
     * @param owner the actor holding this weapon
     * @param map   the current game map
     * @return list of attack actions for adjacent enemies
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        Location here = map.locationOf(owner);

        if (here != null) {
            for (Exit exit : here.getExits()) {
                Location destination = exit.getDestination();
                Actor target = destination.getActor();
                if (target != null && target != owner) {
                    actions.add(new AttackAction(target, exit.getName(), this));
                }
            }
        }

        return actions;
    }

    /**
     * Executes attack with hit chance and damage calculation.
     * Uses string concatenation to build result message.
     * Subclasses can override to add special effects.
     *
     * @param attacker attacking actor
     * @param target   target actor
     * @param map      game map
     * @return attack result message
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {

        // Check for miss
        if (!isHit()) {
            return attacker + " misses " + target + " with " + this;
        }

        // Deal damage
        target.hurt(this.damage);

        // Build result string (can be extended by subclasses)
        String result = String.format("%s %s %s for %d damage with %s",
                attacker, this.verb, target, this.damage, this);

        return result;
    }

    /**
     * Gets base damage value.
     *
     * @return damage amount
     */
    public int damage() {
        return this.damage;
    }

    /**
     * Gets attack verb.
     *
     * @return verb string
     */
    public String verb() {
        return this.verb;
    }

    /**
     * Gets hit rate percentage.
     *
     * @return hit rate (0-100)
     */
    public int chanceToHit() {
        return this.hitRate;
    }

    /**
     *return true if the weapon meets the probability to hit the target
     *
     * @return boolean
     */
    public boolean isHit(){
        return rand.nextInt(100) <= this.hitRate;
    }
}