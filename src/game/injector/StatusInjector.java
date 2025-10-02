package game.injector;

import edu.monash.fit2099.engine.capabilities.Status;
import game.statefulCreature.StatefulCreature;
import game.interfaces.Flammable;
import game.status.Burning;
import game.status.StateStatus;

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
     * Returns a new StateStatus object.
     *
     * @param creature the object that can be handled by the StateStatus to control which turn to change state
     *
     * @return an instance of StateStatus
     */
    public static Status getStateStatus(StatefulCreature creature){
        return new StateStatus(creature);
    }
}
