package game.weapon;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

/**
 * Represents a bite attack as an intrinsic weapon.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class Bite extends IntrinsicWeapon {
    /**
     * Creates a Bite with 50 damage, 50% hit rate, and "bites" as verb and the name is "bite".
     */
    public Bite(int damage, String verb, int hitRate, String name){
        super(damage, verb, hitRate, name);
    //public Bite() {
      //  super(50, "bites", 50, "bite");
    }
}
