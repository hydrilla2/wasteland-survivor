package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.injector.AbilityInjector;
import game.injector.StatusInjector;
import game.interfaces.Flammable;
import game.interfaces.Frostable;

/**
 * Class representing an intrinsic weapon called a dragonbreath.
 * This intrinsic weapon deals 50 damage points with a 90% chance
 * to hit the target.
 * It is expected for the wielder to cause effect on the target if
 * it possesses the ability.
 *
 * @author Tan Le Han
 */
public class DragonBreath extends IntrinsicWeapon {

    /** Duration (in turns) of the burning effect. */
    public static final int BURN_DURATION = 5;

    /** Damage dealt per turn by the burning effect. */
    public static final int BURN_DAMAGE = 3;

    /** Duration (in turns) of the frostbite effect. */
    public static final int FROSTBITE_DURATION = 5;

    /** Damage dealt per turn by the frostbite effect. */
    public static final int FROSTBITE_DAMAGE = 1;

    /**
     * Creates a DragonBreath with 50 damage, 90% hit rate, and "dragon breathe" as verb and the name is "dragonbreath".
     */
    public DragonBreath() {
        super(50, "dragon breathes", 90, "dragonbreath");
    }


    /**
     * Performs the attack action of this weapon(dragonbreath)
     * It also cause effect on the player based on the ability the wielder possesses
     * which is affected by state.
     *
     * @param attacker the actor who performed the attack
     * @param target   the actor who is the target of the attack
     * @param map      the map on which the attack was executed
     * @return result string of attacking the target
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map){
        String result = super.attack(attacker, target, map);
        if (result.contains("misses")) return result;

        if (attacker.hasAbility(AbilityInjector.getCanBurnTarget())) {
            Flammable flammableTarget = target.asCapability(Flammable.class).orElse(null);
            if (flammableTarget != null) {
                target.addStatus(StatusInjector.getBurningStatus(flammableTarget, BURN_DURATION, BURN_DAMAGE));
                result += ", it sets " + target + " on fire!";
            }
        }

        if (attacker.hasAbility(AbilityInjector.getCanFrostbiteTarget())) {
            Frostable frostableTarget = target.asCapability(Frostable.class).orElse(null);
            if (frostableTarget != null){
                target.addStatus(StatusInjector.getFrostbiteStatus(frostableTarget, FROSTBITE_DURATION, FROSTBITE_DAMAGE));
                result += ", it frostbites " + target;
            }

        }

        return result;
    }

}
