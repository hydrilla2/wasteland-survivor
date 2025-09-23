package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An interface for igniter that can be used to ignite the surrounding locations on fire.
 *
 * Implementing classes are expected to manage igniteSurrounding
 * for ignite the surroundings of location
 *
 * @author Tan Le Han
 * @version 2.0
 * @since 2025-09-19
 */
public interface Igniter {

    /**
     * Describe the igniting behavior for the surroundings of the location
     * @param location the {@link Location} to have its surrounding(s) ignited
     * */
    public void igniteSurrounding(Location location);
}
