package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.injector.StatusInjector;
import game.interfaces.Infectious;
import game.status.Infection;

/**
 * Represents a zombie bite attack as an intrinsic weapon that can infect other actor.
 *
 * @author Tan Le Han
 * @version 3.0
 * @since 2025-10-21
 */
public class ZombieBite extends IntrinsicWeapon implements Infectious {

    /** The remaining number of turns the infection effect will last. */
    private final int INFECT_DURATION;

    /** The chance of zombification for the actor each turn */
    private final double INFECT_ZOMBIFY_CHANCE;

    /**
     * Creates a ZombieBite with 10 damage, 80% hit rate, and "bites" as verb
     * and the name is "zombie bite".
     * This also stores the infection duration and zombify chance that the target
     * will receive the infection status accordingly.
     *
     * @param infectDuration duration of the infection status
     * @param infectZombifyChance chance of the zombification(0-1)
     */
    public ZombieBite(int infectDuration, double infectZombifyChance) {
        super(10, "bites", 80, "zombie bite");
        this.INFECT_DURATION = infectDuration;
        this.INFECT_ZOMBIFY_CHANCE = infectZombifyChance;
    }

    /**
     * Sample implementation of the attack method of the zombie bite.
     * If the hit rate is not met, the attacker misses the target.
     * Otherwise, the target is hit, hurting the target by the zombie bite damage,
     * and it will inflict the infection status.
     *
     * @param attacker the actor who performed the attack
     * @param target   the actor who is the target of the attack
     * @param map      the map on which the attack was executed
     * @return the description once the attack is done
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map){
        String result = super.attack(attacker, target, map);
        if (result.contains("misses")) return result;

        if (!isTargetInfected(target))
            result += infect(target);

        return result;
    }

    /**
     * Describe the process of infecting the target actor.
     * @param target the actor to be infected with zombie virus
     * @return string as description about the target being infected
     */
    @Override
    public String infect(Actor target) {
        // use wrapper to obtain the Infection instance
        target.addStatus(createInfectionStatus(target));
        return ", " + target + " is now infected!";
    }

    /**
     * Wrapper around StatusInjector.isInfected so tests can override it.
     * Production implementation delegates to StatusInjector.
     */
    protected boolean isTargetInfected(Actor target) {
        return StatusInjector.isInfected(target);
    }

    /**
     * Wrapper around StatusInjector.getInfectionStatus so tests can override it.
     * Production implementation delegates to StatusInjector.
     */
    protected Status createInfectionStatus(Actor target) {
        return StatusInjector.getInfectionStatus(target, INFECT_DURATION, INFECT_ZOMBIFY_CHANCE);
    }
}
