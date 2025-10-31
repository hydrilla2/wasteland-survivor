package game.weapon;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

/**
 * Represents a wing attack as an intrinsic weapon.
 *
 */
public class Wing extends IntrinsicWeapon {
    /**
     * Creates a Wing with 80 damage, 60% hit rate, and "wings" as verb and the name is "wing".
     */
    public Wing() {
        super(80, "wings", 60, "wing");
    }
}
