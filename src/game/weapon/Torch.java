package game.weapon;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;

import game.ground.Fire;
import game.interfaces.Flammable;
import game.status.Burning;

import java.util.Random;

/**
 * Torch — 10 dmg, 50% hit.
 * On-hit: applies Burning (3 dmg/turn, 0 instant) if target is Flammable.
 * Also ignites all adjacent tiles around the attacker.
 */
public class Torch extends Item implements Weapon {
    private static final int DAMAGE = 10;
    private static final double HIT = 0.50;

    private static final int ON_HIT_DPT = 3;
    private static final int ON_HIT_DURATION = 3;

    private final Random rng = new Random();

    public Torch() {
        super("Torch", 'y', true);
    }

    // helpers (Weapon interface in your engine doesn’t declare these)
    public int damage() { return DAMAGE; }
    public String verb() { return "burns"; }
    public double chanceToHit() { return HIT; }

    public String attack(Actor attacker, Actor target, GameMap map) {
        if (rng.nextDouble() > HIT) {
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
                // if you added Fire(int), you can use new Fire(5) for 5 turns; otherwise keep new Fire()
                adj.setGround(new Fire());
            }
        }

        String result = attacker + " " + verb() + " " + target + " for " + DAMAGE + " damage.";
        if (!target.isConscious()) {
            result += "\n" + target.unconscious(attacker, map);
        }
        return result;
    }

    @Override
    public edu.monash.fit2099.engine.actions.ActionList allowableActions(edu.monash.fit2099.engine.actors.Actor owner,
                                                                         edu.monash.fit2099.engine.positions.GameMap map) {
        edu.monash.fit2099.engine.actions.ActionList actions = new edu.monash.fit2099.engine.actions.ActionList();
        edu.monash.fit2099.engine.positions.Location here = map.locationOf(owner);
        for (edu.monash.fit2099.engine.positions.Exit exit : here.getExits()) {
            edu.monash.fit2099.engine.actors.Actor target = exit.getDestination().getActor();
            if (target != null && target != owner) {
                actions.add(new game.action.TorchAttackAction(target, exit.getName(), this));
            }
        }
        return actions;
    }
}
