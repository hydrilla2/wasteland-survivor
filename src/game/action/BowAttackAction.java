package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.status.Frostbite;
import game.ability.Abilities;
import game.ability.ItemAbility;
import game.interfaces.Frostable;
import game.ability.Abilities;
import game.interfaces.Poissonable;
import game.status.Poissonate;
import game.weapon.GameWeaponItem;
import java.util.Random;

/**
 * Specialised ranged attack action for the {@link game.weapon.Bow}.
 * <p>
 * <ul>
 *   <li><b>Base Damage:</b> 5</li>
 *   <li><b>Hit Chance:</b> 25%</li>
 *   <li><b>Range:</b> up to 3 tiles away</li>
 *   <li>Performs a ranged attack roll and applies damage if successful</li>
 *   <li>Removes the target from the map if they fall unconscious</li>
 * </ul>
 */
public class BowAttackAction extends Action {

    private final Actor target;
    private final String direction;
    private final Weapon weapon;
    private final int range;
    private final Random rand = new Random();

    /**
     * Create a Bow attack action against a target within a specified range.
     *
     * @param target     the actor being attacked
     * @param direction  the relative direction of the target
     * @param weapon     the weapon used (Bow)
     * @param range      the maximum distance this attack can reach
     */
    public BowAttackAction(Actor target, String direction, Weapon weapon, int range) {
        this.target = target;
        this.direction = direction;
        this.weapon = weapon;
        this.range = range;
    }

    /**
     * Convenience constructor: defaults range to 3 (REQ3 spec).
     *
     * @param target     the actor being attacked
     * @param direction  the relative direction of the target
     * @param weapon     the weapon used (Bow)
     */
    public BowAttackAction(Actor target, String direction, Weapon weapon) {
        this(target, direction, weapon, 3);
    }

    /**
     * Executes the Bow attack:
     * <ul>
     *   <li>Rolls to determine if the shot hits (based on Bow's hit rate)</li>
     *   <li>Applies damage if successful</li>
     *   <li>Handles unconscious target state</li>
     * </ul>
     *
     * @param actor the attacker
     * @param map   the current game map
     * @return a description string of the result
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        GameWeaponItem bow = (GameWeaponItem) weapon;

        // Attack roll: check if the shot hits
        if (!(rand.nextInt(100) <= bow.chanceToHit())) {
            return actor + " shoots but misses " + target;
        }

        if(bow.hasAbility(Abilities.POISON)){

            Location locationOfTarget = map.locationOf(target);
            Poissonable PoissonableTarget = locationOfTarget.getActorAs(Poissonable.class);
            actor.addStatus(new Poissonate(PoissonableTarget,3,10));
        }
            // Apply base damage
        target.hurt(bow.damage());
        String result = actor + " shoots " + target + " with " + weapon + " for " + bow.damage() + " damage";

        if (bow.hasAbility(ItemAbility.FROSTBITE) && !target.hasAbility(Abilities.COLD_RESISTANT)){
            Location locationOfTarget = map.locationOf(target);
            Frostable FrostableTarget =
                    locationOfTarget.getActorAs(Frostable.class);
            target.addStatus(new Frostbite(FrostableTarget,3,1));
        }

        // Handle unconscious target
        if (!target.isConscious()) {
            result += "\n" + target.unconscious(actor, map);
        }

        return result;
    }

    /**
     * @param actor the actor performing the action
     * @return a description for displaying in the action menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " shoot " + target + " with " + weapon.toString() + " (range " + range + ")";
    }
}
