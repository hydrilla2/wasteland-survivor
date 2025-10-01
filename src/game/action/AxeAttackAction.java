package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.Frostbite;
import game.ability.Abilities;
import game.ability.ItemAbility;
import game.interfaces.Frostable;
import game.interfaces.Poissonable;
import game.status.BleedingStatus;
import game.weapon.GameWeaponItem;

import java.util.Random;

/**
 * Special action for Axe attacks that can cause bleeding.
 * This action allows an actor to attack a target with an Axe,
 * with a chance to cause a bleeding effect.
 */
public class AxeAttackAction extends Action {

    private final Actor target;
    private final String direction;
    private final Weapon weapon;
    private final Random rand = new Random();
    private static final double BLEED_CHANCE = 1; // 50% chance to cause
    // bleeding

    /**
     * Constructor for AxeAttackAction
     *
     * @param target the target to attack
     * @param direction the direction of the target
     * @param weapon the weapon to use for the attack
     */
    public AxeAttackAction(Actor target, String direction, Weapon weapon) {
        this.target = target;
        this.direction = direction;
        this.weapon = weapon;
    }

    /**
     * Executes the attack action.
     * Has a chance to apply a bleeding effect to the target.
     *
     * @param actor the actor performing the attack
     * @param map the game map
     * @return a description of the attack result
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        GameWeaponItem gameWeapon = (GameWeaponItem) weapon;

        // Attack roll: check if the hit succeeds
        if (!(rand.nextInt(100) <= gameWeapon.chanceToHit())) {
            return actor + " attacks " + target + " with " + weapon + " but misses";
        }

        // Apply base damage
        int damage = gameWeapon.damage();
        target.hurt(damage);
        String result = actor + " attacks " + target + " with " + weapon + " for " + damage + " damage";

        // Apply bleeding effect if target is still conscious
        if (target.isConscious() && rand.nextDouble() <= BLEED_CHANCE) {
            target.addStatus(new BleedingStatus());
            result += "\n" + target + " is bleeding! (10 damage per turn for 2 turns)";
        }

        if (gameWeapon.hasAbility(ItemAbility.FROSTBITE) && !target.hasAbility(Abilities.COLD_RESISTANT)){
            Location locationOfTarget = map.locationOf(target);
            Frostable FrostableTarget =
                    locationOfTarget.getActorAs(Frostable.class);
            target.addStatus(new Frostbite(FrostableTarget,3,1));
        }

        // Handle unconscious target
        if (!target.isConscious()) {
            result += "\n" + target + " falls unconscious!";
            map.removeActor(target);
        }

        return result;
    }

    /**
     * Returns a description of the action for the menu.
     *
     * @param actor the actor performing the action
     * @return a description of the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + target + " at " + direction + " with " + weapon.toString();
    }
}