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
 * A weapon that not only inflicts direct damage but also interacts dynamically
 * with the environment by spreading fire and applying burning effects to targets.
 *
 * @author Farida Aiad
 * @version 1.0
 * @since 2025-10-3
 */
public class Torch extends GameWeaponItem implements Igniter {

    /** The damage dealt per turn by the {@link Burning} status. */
    private final int BURN_DAMAGE_PER_TURN = 3;
    /** The duration (in turns) for which the {@link Burning} status persists. */
    private final int BURN_DURATION = 7;

    /** Turns that the ignited fire will last */
    private static final int FIRE_EXIST_TURN = 5;
    /** Damage of burning of the ignited fire will inflict on the actor */
    private static final int FIRE_BURNING_DAMAGE = 5;
    /** Turns of burning caused by the ignited fire last on the actor */
    private static final int FIRE_BURNING_TURN = 5;

    /**
     * Constructs a {@code Torch} weapon with fixed damage, hit rate, and verb.
     * The {@code Torch} visually appears as the character 'y' in the map.
     */
    public Torch() {
        super("Torch", 'y', 10, "burns", 50);
    }

    /**
     * Ignites all adjacent ground tiles surrounding the given location by
     * replacing them with {@link Fire} instances.
     *
     * @param location the central location around which fire spreads
     */
    @Override
    public void igniteSurrounding(Location location) {
        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();
            adjacent.setGround(new Fire(FIRE_EXIST_TURN, FIRE_BURNING_DAMAGE, FIRE_BURNING_TURN));
        }
    }

    /**
     * Executes an attack on a target using the {@code Torch}.
     *
     * @param attacker the actor performing the attack
     * @param target the actor being attacked
     * @param map the current game map where the attack occurs
     * @return a descriptive string of the combat result, including hit, burn, and fire effects
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        if (!this.isHit()) {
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
