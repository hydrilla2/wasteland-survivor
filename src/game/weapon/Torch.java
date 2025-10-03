package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.ground.Fire;
import game.interfaces.Flammable;
import game.interfaces.Igniter;
import game.status.Burning;

import java.util.Random;

/**
 * Torch weapon that ignites targets and spreads fire.
 * Deals 10 damage with 50% hit rate.
 * On hit: sets target on fire (7 turns, 3 damage/turn) and ignites surrounding tiles.
 *
 * @author Tan Ying Bin
 * @version 3.0
 * @since 2025-09-10
 */
public class Torch extends GameWeaponItem implements Igniter {

    /** Burn damage applied per turn */
    private static final int BURN_DAMAGE_PER_TURN = 3;

    /** Number of turns burning status lasts */
    private static final int BURN_DURATION = 7;

    /**
     * Constructs a Torch with predefined stats.
     * 10 damage, 50% hit rate, "burns" verb.
     */
    public Torch() {
        super("Torch", 'y', 10, "burns", 50);
    }

    /**
     * Ignites all adjacent tiles by converting them to Fire ground.
     *
     * @param location center location to ignite around
     */
    @Override
    public void igniteSurrounding(Location location) {
        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();
            adjacent.setGround(new Fire());
        }
    }

    /**
     * Executes Torch attack with burning and fire spread effects.
     * Builds result string progressively to include all effects.
     *
     * @param attacker attacking actor
     * @param target   target actor
     * @param map      game map
     * @return complete attack result message
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        Random rand = new Random();

        // Check for miss
        if (rand.nextInt(100) >= chanceToHit()) {
            return attacker + " misses " + target + " with " + this;
        }

        // Deal damage
        target.hurt(damage());

        // Build result string progressively
        String result = String.format("%s %s %s for %d damage with %s",
                attacker, verb(), target, damage(), this);

        // Apply burning status
        target.asCapability(Flammable.class).ifPresent(flammable -> {
            target.addStatus(new Burning(flammable, BURN_DURATION, BURN_DAMAGE_PER_TURN));
        });
        result += " and sets them on fire!";

        // Ignite surrounding tiles
        igniteSurrounding(map.locationOf(attacker));
        result += " Fire spreads to surrounding tiles!";

        return result;
    }
}