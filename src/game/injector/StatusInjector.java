package game.injector;

import edu.monash.fit2099.engine.capabilities.Status;
import game.interfaces.Flammable;
import game.interfaces.Frostable;
import game.interfaces.Poissonable;
import game.status.Burning;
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

    public static Status getFrostbiteStatus(Frostable frostable, int duration, int damage){
        return new Frostbite(frostable, duration, damage);
    }

    public static Status getPoissonateStatus(Poissonable poissonable, int duration, int damage){
        return new Poissonate(poissonable, duration, damage);
    }
}
