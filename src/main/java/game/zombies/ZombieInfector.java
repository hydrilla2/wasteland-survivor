package game.zombies;

import game.weapon.ZombieBite;

/**
 * Class that represent an Infector Zombie
 *
 * Infector Zombie have higher infection chance and duration than other zombie type,
 * and actor with low Max HP will zombify into this type.
 *
 * @author Tan Le Han
 * @version 3.0
 * @since 2025-10-21
 */
public class ZombieInfector extends Zombie{

    /** The remaining number of turns the infection effect will last. */
    private final int INFECT_DURATION = 8;

    /** The chance of zombification for the actor each turn */
    private final double INFECT_ZOMBIFY_CHANCE = 0.8;

    /**
     * The constructor of the ZombieInfector class.
     */
    public ZombieInfector() {
        super("ZombieInfector", 'z', 100);
        this.setIntrinsicWeapon(new ZombieBite(INFECT_DURATION, INFECT_ZOMBIFY_CHANCE));
    }
}
