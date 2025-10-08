package game.injector;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import game.interfaces.*;
import game.statefulCreature.StatefulCreature;
import game.status.BleedingStatus;
import game.status.Burning;
import game.status.StateStatus;
import game.status.*;
import game.status.Frostbite;
import game.status.Poissonate;

/**
 * Utility class that provides factory methods to inject Status instances.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-27
 */
public final class StatusInjector {

    /**
     * Private constructor to prevent instantiation.
     */
    private StatusInjector() {

    }

    /**
     * Returns a new Burning object.
     *
     * @param flammable the object that can be burned
     * @param duration the existing turns of the status
     * @param damage the value of damage on the flammable
     *
     * @return an instance of Burning
     */
    public static Status getBurningStatus(Flammable flammable, int duration, int damage){
        return new Burning(flammable, duration, damage);
    }

    /**
     * Creates and returns a new {@link BleedingStatus}.
     * <p>
     * This effect causes gradual health loss over a short duration.
     * Typically applied by weapons such as {@code Axe}.
     *
     * @return a new instance of {@link BleedingStatus}
     */
    public static Status getBleedingStatus(Bleedable bleedable, int damagePerTick, int duration){
        return new BleedingStatus(bleedable,damagePerTick,duration);
    }

    /**
     * Creates a healing status for the given actor.
     *
     * @param actor the actor to receive healing
     * @param duration duration of the healing effect
     * @param healingPoint amount of health to restore each tick
     * @return a new Healing status
     */
    public static Status getHealingStatus(Actor actor,int duration,int healingPoint){
        return new Healing(actor,duration,healingPoint);
    }


    /**
     * Creates a state status for a StatefulCreature.
     *
     * @param creature the creature whose state will be managed
     * @return a new StateStatus
     */
    public static Status getStateStatus(StatefulCreature creature){
        return new StateStatus(creature);
        }

    /**
     * Creates a state status for a StatefulCreature.
     * Creates and returns a new {@link Frostbite} status.
     * <p>
     * This effect deals minor damage each turn and may interact with
     * resistance abilities such as {@code COLD_RESISTANT}.
     *
     * @return a new StateStatus
     * @param frostable the target that can be affected by frostbite
     * @param duration  the number of turns the effect lasts
     * @param damage    the damage dealt per turn
     * @return a new instance of {@link Frostbite}
     */
    public static Status getFrostbiteStatus(Frostable frostable, int duration, int damage){
        return new Frostbite(frostable, duration, damage);
    }

    /**
     * Creates and returns a new {@link Poissonate} (poison) status.
     * <p>
     * This effect inflicts periodic damage over time to a {@link Poissonable} target.
     * Commonly applied via {@code Yewberry}-based coatings or poisoned weapons.
     *
     * @param poissonable the target that can be poisoned
     * @param duration    the number of turns the poison remains active
     * @param damage      the damage dealt per turn
     * @return a new instance of {@link Poissonate}
     */
    public static Status getPoissonateStatus(Poissonable poissonable, int duration, int damage){
        return new Poissonate(poissonable, duration, damage);
    }

    /**
     * Creates and returns a new {@link SurvivalAttritionStatus}.
     * <p>
     * This status gradually decreases the actor’s survival-related
     * attributes (e.g. {@code HYDRATION} and {@code WARMTH})
     * each turn to simulate environmental exhaustion or cold.
     * </p>
     *
     * @param actor the actor affected by environmental attrition
     * @return a new instance of {@link SurvivalAttritionStatus}
     */
    public static Status getSurvivalAttritionStatus(Actor actor){
        return new SurvivalAttritionStatus(actor);
    }

    /**
     * Creates and returns a {@link Spawning} status that enables periodic
     * creature spawning behaviour for a {@link Spawnable} ground or entity.
     *
     * @param spawnable             the entity capable of spawning new creatures
     * @param turn                  number of turns between spawn checks
     * @param probabilityToBeSpawn  probability (0–100) that spawning occurs on each check
     * @return a new instance of {@link Spawning}
     */
    public static Status getSpawningStatus(Spawnable spawnable, int turn, int probabilityToBeSpawn){
        return new Spawning(spawnable, turn, probabilityToBeSpawn);
    }
}
