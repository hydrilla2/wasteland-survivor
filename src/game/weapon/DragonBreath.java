package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

/**
 * Class representing an intrinsic weapon called a dragonbreath.
 * This intrinsic weapon deals 50 damage points with a 90% chance
 * to hit the target.
 * @author Tan Le Han
 */
public class DragonBreath extends IntrinsicWeapon {

    /**
     * Creates a DragonBreath with 50 damage, 90% hit rate, and "dragon breathe" as verb and the name is "dragonbreath".
     */
    public DragonBreath() {
        super(50, "dragon breathes", 90, "dragonbreath");
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map)


}
