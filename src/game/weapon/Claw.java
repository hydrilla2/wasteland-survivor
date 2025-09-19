package game.weapon;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

/**
 * Represents a claw attack as an intrinsic weapon.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class Claw extends IntrinsicWeapon {

    /**
     * Creates a Claw with 75 damage, 80% hit rate, and "claws" as verb and the name is "claw".
     */
    public Claw() {
        super(75, "claws", 80, "claw");
    }

}
