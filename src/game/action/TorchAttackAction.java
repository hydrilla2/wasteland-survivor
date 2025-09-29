package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.ground.Fire;
import game.interfaces.Flammable;
import game.status.Burning;
import game.weapon.GameWeaponItem;

import java.util.Random;

/**
 * Specialised attack action for the Torch weapon.
 * <p>
 *
 * <ul>
 *   <li>Deals 10 base damage with a 50% chance to hit</li>
 *   <li>On hit, applies {@link Burning} status to flammable targets
 *       (3 damage per turn for 7 turns, stackable)</li>
 *   <li>Ignites all adjacent tiles around the attacker with {@link Fire},
 *       which lasts for 3 turns and deals 5 damage per turn to actors that step on it</li>
 *   <li>Removes the target from the map if they fall unconscious</li>
 * </ul>
 *
 * This class separates Torch-specific mechanics from the generic {@link Action} system.
 */
public class TorchAttackAction extends Action {

    private final Actor target;
    private final String direction;
    private final Weapon weapon;
    private final Random rand = new Random();

    /** Duration (turns) the target burns when hit. */
    private static final int TARGET_BURN_DURATION = 7;

    /** Damage dealt per turn by burning. */
    private static final int TARGET_BURN_DAMAGE = 3;

    /**
     * Create a Torch attack action against a target.
     *
     * @param target     the actor being attacked
     * @param direction  the relative direction of the target
     * @param weapon     the weapon used (Torch)
     */
    public TorchAttackAction(Actor target, String direction, Weapon weapon) {
        this.target = target;
        this.direction = direction;
        this.weapon = weapon;
    }

    /**
     * Executes the Torch attack:
     * <ul>
     *   <li>Rolls to determine if the attack hits (based on Torch's hit rate)</li>
     *   <li>Deals damage and may apply {@link Burning} to the target</li>
     *   <li>Spawns fire in adjacent tiles around the attacker</li>
     *   <li>Handles target unconscious state</li>
     * </ul>
     *
     * @param actor the attacker
     * @param map   the current game map
     * @return a description string of the result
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

        // Apply Burning effect if target is flammable
        if (target instanceof Flammable flammable) {
            target.addStatus(new Burning(flammable, TARGET_BURN_DURATION, TARGET_BURN_DAMAGE));
            result += "\n" + target + " is burning! (3 damage per turn for 7 turns)";
        }

        // Ignite surrounding tiles
        Location here = map.locationOf(actor);
        for (Exit e : here.getExits()) {
            Location adj = e.getDestination();
            if (!(adj.getGround() instanceof Fire)) {
                adj.setGround(new Fire());
            }
        }
        result += "\nFire ignites around " + actor + "!";

        // Handle unconscious target
        if (!target.isConscious()) {
            result += "\n" + target + " falls unconscious!";
            map.removeActor(target);
        }

        return result;
    }

    /**
     * @param actor the actor performing the action
     * @return a description for displaying in the action menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + target + " with Torch";
    }
}
