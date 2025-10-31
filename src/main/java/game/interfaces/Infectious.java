package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * An interface for weapon that that can infect zombie virus on actor.
 *
 * Implementing classes are expected to make the target infected with virus.
 *
 * @author Tan Le Han
 * @version 3.0
 * @since 2025-10-21
 */
public interface Infectious {

    /**
     * Describe the process of infecting the target actor.
     * @param target the actor to be infected with zombie virus
     * @return string as description about the target being infected
     */
    String infect(Actor target);
}
