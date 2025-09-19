package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;

/**
 * An interface for teleportable that can be used to teleport by {@link Actor}.
 *
 * Implementing classes are expected to manage teleportBy and have a getter/setter
 * for teleport location
 *
 * @author Tan Le Han
 * @version 2.0
 * @since 2025-09-19
 */
public interface Teleportable {

    public String teleportBy(Actor actor, Location location);

    /**
     * Gets the teleportation locations.
     *
     * @return all possible locations of teleportation
     */
    public ArrayList<Location> getTeleportLocations();

    /**
     * Adds a teleportation location.
     */
    public default void addLocation(Location location) {
        this.getTeleportLocations().add(location);
    }
}
