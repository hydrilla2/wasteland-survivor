package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;

/**
 * Attack a target actor using either a supplied Weapon or the attacker's intrinsic weapon.
 *
 * Code adapted from the edu.monash.fit2099.demo.forest.AttackAction provided by Monash University.
 *
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * Tan Ying Bin (base), REQ3 extension
 * @version 1.1
 * @since 2025-09-10
 */
public class AttackAction extends Action {

    /** Target to attack. */
    private final Actor target;

    /** Direction text (for menu). */
    private final String direction;

    /** Weapon to use (nullable = use intrinsic). */
    private Weapon weapon;

    /**
     * Creates an attack action using the actor's intrinsic weapon.
     *
     * @param target    the actor to attack
     * @param direction the direction description for display
     */
    public AttackAction(Actor target, String direction) {
        this.target = target;
        this.direction = direction;
        this.weapon = null;
    }

    /**
     * Creates an attack action using a specific weapon.
     *
     * @param target    the actor to attack
     * @param direction the direction description for display
     * @param weapon    the weapon to use for the attack
     */
    public AttackAction(Actor target, String direction, Weapon weapon) {
        this.target = target;
        this.direction = direction;
        this.weapon = weapon;
    }

    /**
     * Executes the attack action.
     * Uses the specified weapon, or the actor's intrinsic weapon if none provided.
     * Handles target unconsciousness if health reaches zero.
     *
     * @param actor the actor performing the attack
     * @param map   the game map where the attack occurs
     * @return a description of the attack result
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if (weapon == null) {
            weapon = actor.getIntrinsicWeapon();
        }

        String result = weapon.attack(actor, target, map);

        if (!target.isConscious()) {
            result += "\n" + target.unconscious(actor, map);
        }
        return result;
    }

    /**
     * Returns a description of this action for display in the menu.
     *
     * @param actor the actor performing the action
     * @return a string describing the attack action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + target + " at " + direction + " with "
                + (weapon != null ? weapon : "Intrinsic Weapon");
    }
}