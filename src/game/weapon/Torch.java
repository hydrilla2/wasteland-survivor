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

/**
 * Torch: 10 dmg, 50% hit rate; melee weapon that sets enemies on fire and ignites nearby tiles.
 * <p>
 * Features:
 * <ul>
 *   <li><b>Damage:</b> 10 per hit</li>
 *   <li><b>Hit Chance:</b> 50%</li>
 *   <li><b>Status Effect:</b> Applies {@link Burning} for 7 turns (3 dmg/turn) to {@link Flammable} targets</li>
 *   <li><b>Special:</b> Ignites adjacent tiles by converting them to {@link Fire}</li>
 *   <li><b>Range:</b> Melee (adjacent only)</li>
 * </ul>
 *
 * <p>This weapon extends {@link GameWeaponItem} and implements {@link Igniter}, allowing it
 * to spread fire in its surroundings after each successful attack.</p>
 *
 * @author Farida
 * @version 2.0
 * @since 2025-09-29
 */
public class Torch extends GameWeaponItem implements Igniter {

    /** Damage dealt per turn by the burning status. */
    private static final int BURN_DAMAGE_PER_TURN = 3;

    /** Number of turns the burning status lasts. */
    private static final int BURN_DURATION = 7;

    /**
     * Constructs a {@code Torch} weapon with predefined attributes:
     * 10 base damage and 50% hit chance.
     */
    public Torch() {
        super("Torch", 'y', 10, "burns", 50);
    }

    /**
     * Ignites all adjacent tiles by replacing their ground with {@link Fire}.
     * <p>
     * This method is called after each successful attack to visually and
     * mechanically simulate fire spreading around the attacker.
     *
     * @param location the current location of the igniter (usually the attacker)
     */
    @Override
    public void igniteSurrounding(Location location) {
        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();
            adjacent.setGround(new Fire());
        }
    }

    /**
     * Executes a torch attack.
     * <p>
     * Behavior:
     * <ul>
     *   <li>Deals base damage if the hit succeeds</li>
     *   <li>50% chance to miss based on hit rate</li>
     *   <li>If target implements {@link Flammable}, applies {@link Burning}</li>
     *   <li>After a successful hit, spreads {@link Fire} to adjacent tiles</li>
     * </ul>
     *
     * @param attacker the actor performing the attack
     * @param target   the actor being attacked
     * @param map      the current game map
     * @return a string describing the result of the attack
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        if (rand.nextInt(100) >= this.hitRate) {
            return attacker + " misses " + target + " with " + this;
        }

        // Deal base damage
        target.hurt(this.damage);

        // Build base result message
        String result = String.format("%s %s %s for %d damage with %s",
                attacker, this.verb, target, this.damage, this);

        // Apply Burning if target can burn
        Flammable flammable = target.asCapability(Flammable.class).orElse(null);
        if (flammable != null) {
            target.addStatus(StatusInjector.getBurningStatus(flammable, BURN_DURATION, BURN_DAMAGE_PER_TURN));
            result += " and sets them on fire!";
        }

        // Ignite adjacent tiles around the attacker
        igniteSurrounding(map.locationOf(attacker));
        result += " Fire spreads to surrounding tiles!";

        return result;
    }
}
