package game.interfaces;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Abstraction for zombifying an actor.
 * High-level code (e.g. Infection) depends on this interface, not on a concrete implementation.
 *
 * @author Tan Le Han
 * @since 21/10/2025
 * @version 3.0
 */
public interface Zombifier {
    /**
     * Attempt to zombify an actor at the given location.
     *
     * @param location the location where zombification occurs
     * @param actor the actor being zombified
     * @return a message describing the zombification outcome
     * @throws GameEngineException if zombification fails
     */
    String zombify(Location location, Actor actor) throws GameEngineException;
}