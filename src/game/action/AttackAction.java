package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;

/**
 * Action that attacks target actor with intrinsic weapon.
 *
 * Code adapted from the edu.monash.fit2099.demo.forest.AttackAction provided by Monash University.
 *
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class AttackAction extends Action {

    /**
     * The Actor that is to be attacked
     */
    private Actor target;

    /**
     * The direction of incoming attack.
     */
    private String direction;

    /**
     * Weapon used for the attack
     */
    private Weapon weapon = null;

    /**
     * Constructor with intrinsic weapon as default
     *
     * @param target the actor to attack
     * @param direction the direction where the attack should be performed (only
     * used for display purposes)
     */
    public AttackAction(Actor target, String direction) {
        this.target = target;
        this.direction = direction;
    }

    /**
     * Executes the attack. The attack
     * defaults to the actor's intrinsic weapon. If the target
     * becomes unconscious, triggers the unconscious method from target.
     *
     * @param actor the actor performs the attack
     * @param map   the game map where the attack happens
     * @return a description of the attack and its outcome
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
     * Returns a description of this action for display on menu.
     *
     * @param actor the actor performs the attack
     * @return a string describes the attack action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + target + " at " + direction + " with " + (weapon != null ? weapon : "Intrinsic Weapon");
    }
}
