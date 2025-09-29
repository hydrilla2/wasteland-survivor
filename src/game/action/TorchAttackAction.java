package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;

import game.ground.Fire;
import game.interfaces.Flammable;

import java.util.Random;

package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import java.util.Random;
import game.ground.Fire;
import game.interfaces.Flammable;
import game.status.Burning;

package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import java.util.Random;
import game.action.TorchAttackAction;
import game.ground.Fire;
import game.interfaces.Flammable;
import game.status.Burning;

/**
 * Torch — 10 dmg, 50% hit.
 * On-hit: applies Burning (3 dmg/turn, 0 instant) if target is Flammable.
 * Also ignites all adjacent tiles around the attacker.
 */
public class Torch extends GameWeaponItem {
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

    public String attack(Actor attacker, Actor target, GameMap map) {
        if (rng.nextInt(100) >= HIT_PERCENT) {
            return attacker + " " + verb() + " at " + target + " but misses.";
        }

        // base damage
        target.hurt(DAMAGE);

        // add status only if target supports Flammable
        if (target instanceof Flammable) {
            target.addStatus(new Burning((Flammable) target, ON_HIT_DURATION, ON_HIT_DPT));
        }

        // ignite all adjacent tiles around the attacker
        Location center = map.locationOf(attacker);
        for (Exit e : center.getExits()) {
            Location adj = e.getDestination();
            if (!(adj.getGround() instanceof Fire)) {
                adj.setGround(new Fire());
            }
        }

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
            Actor target = exit.getDestination().getActor();
            if (target != null && target != owner) {
                actions.add(new TorchAttackAction(target, exit.getName(), this));
            }
        }
        return actions;
    }
}
