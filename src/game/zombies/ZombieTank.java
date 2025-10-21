package game.zombies;

import game.weapon.ZombieBite;

/**
 * Class that represent a Tank Zombie
 *
 * Tank Zombie have higher health(obviously) than other zombie type,
 * and actor with high Max HP will zombify into this type.
 *
 * @author Tan Le Han
 * @version 3.0
 * @since 2025-10-21
 */
public class ZombieTank extends Zombie{

    /** The remaining number of turns the infection effect will last. */
    private final int INFECT_DURATION = 3;

    /** The chance of zombification for the actor each turn */
    private final double INFECT_ZOMBIFY_CHANCE = 0.5;

    /**
     * The constructor of the ZombieTank class.
     */
    public ZombieTank() {
        super("ZombieTank", 'Z', 300);
        this.setIntrinsicWeapon(new ZombieBite(INFECT_DURATION, INFECT_ZOMBIFY_CHANCE));
    }
}
