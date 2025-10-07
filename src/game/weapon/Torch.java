package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.ground.Fire;
import game.injector.StatusInjector;
import game.interfaces.Flammable;
import game.interfaces.Igniter;
import game.status.Burning;

/** Torch: 10 dmg, 50% hit; sets target Burning (7 turns, 3 dmg/turn) and ignites adjacent tiles. */
public class Torch extends GameWeaponItem implements Igniter {

    private static final int BURN_DAMAGE_PER_TURN = 3;
    private static final int BURN_DURATION = 7;

    /** Turns that the ignited fire will last */
    private static final int FIRE_EXIST_TURN = 5;
    /** Damage of burning of the ignited fire will inflict on the actor */
    private static final int FIRE_BURNING_DAMAGE = 5;
    /** Turns of burning caused by the ignited fire last on the actor */
    private static final int FIRE_BURNING_TURN = 5;

    public Torch() {
        super("Torch", 'y', 10, "burns", 50);
    }

    /** Convert all adjacent tiles to Fire ground. */
    @Override
    public void igniteSurrounding(Location location) {
        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();
            adjacent.setGround(new Fire(FIRE_EXIST_TURN, FIRE_BURNING_DAMAGE, FIRE_BURNING_TURN));
        }
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        if (rand.nextInt(100) >= this.hitRate) {
            return attacker + " misses " + target + " with " + this;
        }

        // Deal damage
        target.hurt(this.damage);

        // Build result string (can be extended by subclasses)
        String result = String.format("%s %s %s for %d damage with %s",
                attacker, this.verb, target, this.damage, this);

        // Apply Burning if target is Flammable (no instanceof; use capability)
        Flammable flammable = target.asCapability(Flammable.class).orElse(null);
        if (flammable != null) {
            target.addStatus(StatusInjector.getBurningStatus(flammable, BURN_DURATION, BURN_DAMAGE_PER_TURN));
            result += " and sets them on fire!";
        }

        // Spread fire around attacker
        igniteSurrounding(map.locationOf(attacker));
        result += " Fire spreads to surrounding tiles!";
        return result;
    }
}
