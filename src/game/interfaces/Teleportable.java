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

    /**
     * Describe the teleport behavior for the actor on the location.
     *
     * @param actor the {@link Actor} can teleport
     * @param source the {@link Location} to be teleported from
     * @param destination the {@link Location} to be teleported to
     * @return a message describe the outcome of the teleport action
     */
    public String teleportBy(Actor actor, Location source, Location destination);

    /**
     * Adds a teleportation location.
     * @param location to be added for teleportation
     */
    public void addLocation(Location location);

    /**
     * Returns the chance of Malfunction that teleport actor to
     * random location instead
     * @return chance of malfunction from 0-1
     */
    public double getMalfunctionChance();
}
