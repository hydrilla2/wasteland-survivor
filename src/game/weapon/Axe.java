package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.status.BleedingStatus;

import java.util.Random;

/**
 * Axe weapon with bleeding effect.
 * Deals 15 damage with 75% hit rate.
 * 50% chance to inflict bleeding status (10 damage/turn for 2 turns).
 *
 * @author Tan Ying Bin
 * @version 3.0
 * @since 2025-09-10
 */
public class Axe extends GameWeaponItem {

    /** Chance to inflict bleeding as percentage (0-100) */
    private static final int BLEEDING_CHANCE = 50;

    /**
     * Constructs an Axe with predefined stats.
     * 15 damage, 75% hit rate, "chops" verb.
     */
    public Axe() {
        super("Axe", 'p', 15, "chops", 75);
    }

    /**
     * Executes Axe attack with potential bleeding effect.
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

        // Add bleeding effect if triggered
        if (rand.nextInt(100) < BLEEDING_CHANCE) {
            target.addStatus(new BleedingStatus());
            result += " and causes bleeding!";
        }

        return result;
    }
}