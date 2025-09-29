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
 *   @author Riordan D. Alfredo
 * Modified by:
 *   Tan Ying Bin (base), REQ3 extension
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

    /** Use intrinsic weapon. */
    public AttackAction(Actor target, String direction) {
        this.target = target;
        this.direction = direction;
        this.weapon = null;
    }

    /** Force using a specific weapon (e.g., Axe or Torch). */
    public AttackAction(Actor target, String direction, Weapon weapon) {
        this.target = target;
        this.direction = direction;
        this.weapon = weapon;
    }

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

    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + target + " at " + direction + " with "
                + (weapon != null ? weapon : "Intrinsic Weapon");
    }
}
