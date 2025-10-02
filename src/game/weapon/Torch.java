package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import java.util.Random;
import game.injector.ActionInjector;
import game.ground.Fire;
import game.interfaces.Flammable;
import game.interfaces.Igniter;
import game.status.Burning;

/**
 * Torch weapon that deals 10 damage with a 50% chance to hit.
 * <p>
 * According to Assignment 2 REQ3:
 * <ul>
 *   <li><b>Base Damage:</b> 10</li>
 *   <li><b>Hit Chance:</b> 50%</li>
 *   <li><b>Burn Effect:</b> On hit, target burns for 7 turns, 3 damage per turn (stackable)</li>
 *   <li><b>Fire Spread:</b> Attacking with a torch spawns fire on surrounding tiles
 *       of the attacker for 5 turns. Fire deals 5 damage per turn for 5 turns to
 *       actors that move through it. Ground where fire spawns turns into Dirt.</li>
 * </ul>
 * <p>
 * This weapon prioritises utility and area denial over raw damage.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 1.0
 */
public class Torch extends GameWeaponItem implements Igniter {
    private static final int DAMAGE = 10;
    private static final int HIT_PERCENT = 50;

    private static final int ON_HIT_DPT = 3;
    private static final int ON_HIT_DURATION = 3;

    private final Random rng = new Random();

    public Torch() {
        super("Torch", 'y', DAMAGE, "burns", HIT_PERCENT);
    }

    // helpers for custom attack flow
    public int damage() { return DAMAGE; }
    public String verb() { return "burns"; }
    public int chanceToHit() { return HIT_PERCENT; }

    /**
     * Ignite surrounding tiles around the provided location.
     */
    @Override
    public void igniteSurrounding(Location location) {
        for (Exit e : location.getExits()) {
            Location adj = e.getDestination();
            // Check if ground is already Fire using instanceof
            if (!(adj.getGround() instanceof Fire)) {
                adj.setGround(new Fire());
            }
        }
    }

    public String attack(Actor attacker, Actor target, GameMap map) {
        if (rng.nextInt(100) >= HIT_PERCENT) {
            return attacker + " " + verb() + " at " + target + " but misses.";
        }

        // base damage
        target.hurt(DAMAGE);

        // add status only if target supports Flammable (typed capability)
        Flammable flammable = target.asCapability(Flammable.class).orElse(null);
        if (flammable != null) {
            target.addStatus(new Burning(flammable, ON_HIT_DURATION, ON_HIT_DPT));
        }

        // ignite all adjacent tiles around the attacker using Igniter
        igniteSurrounding(map.locationOf(attacker));

        String result = attacker + " " + verb() + " " + target + " for " + DAMAGE + " damage.";
        if (!target.isConscious()) {
            result += "\n" + target.unconscious(map);
        }
        return result;
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        Location here = map.locationOf(owner);
        for (Exit exit : here.getExits()) {
            Actor target = exit.getDestination().getActorAs(Actor.class);
            if (target != null && target != owner) {
                actions.add(ActionInjector.getAttackAction(target, exit.getName(), this));
            }
        }
        return actions;
    }
}