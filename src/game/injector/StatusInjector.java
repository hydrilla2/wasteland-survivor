package game.injector;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import game.statefulCreature.StatefulCreature;
import game.interfaces.Flammable;
import game.status.Burning;
import game.status.StateStatus;
import game.status.*;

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
}
