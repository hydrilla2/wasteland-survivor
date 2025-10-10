package game.ground;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.injector.ActionInjector;
import game.interfaces.Igniter;
import game.interfaces.Teleportable;

import java.util.ArrayList;
import java.util.List;

/**
 * A type of ground representing a teleportation door
 * Such ground can be used by actor to teleport to other location(s)
 * After usage, it's destination surroundings will be caught on fire
 * due to how powerful it is
 *
 * @author Tan Le Han
 * @since 19/9/2025
 */
public class TeleDoor extends Ground implements Teleportable, Igniter {

    /** Chance of malfunction (0-1) */
    private static final double MALFUNCTION_CHANCE = 0;
    /** Locations that it can teleport to */
    private final ArrayList<Location> locations = new ArrayList<>();

    /** Turns that the ignited fire will last */
    private static final int FIRE_EXIST_TURN = 3;
    /** Damage of burning of the ignited fire will inflict on the actor */
    private static final int FIRE_BURNING_DAMAGE = 5;
    /** Turns of burning caused by the ignited fire last on the actor */
    private static final int FIRE_BURNING_TURN = 5;

    /** ignite surrounding range */
    private final int IGNITE_RANGE = 1;

    /**
     * Constructor for TeleDoor.
     * Initializes with the display character '#' and name "Tele-door".
     */
    public TeleDoor() {
        super('#', "Tele-door");
    }

    /**
     * Returns the chance of Malfunction that teleport actor to
     * random location instead
     * @return chance of malfunction from 0-1
     */
    @Override
    public double getMalfunctionChance() {
        return MALFUNCTION_CHANCE;
    }

    /**
     * Provides teleportation action(s) to the actor for each location
     *
     * @param actor the Actor that can perform such action
     * @param location the current Location
     * @param direction the direction of the Ground from the Actor
     * @return all TeleportAction(s) from this class
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction){
        ActionList actions = super.allowableActions(actor, location, direction);
        for (Location destination : locations){
            if (destination.canActorEnter(actor)) {
                actions.add(
                        ActionInjector.getTeleportAction(
                                this, location, destination, this.getMalfunctionChance()));
            }
        }
        return actions;
    }

    /**
     * Describe the Teleport behaviour for the actor
     * It also sets the destination surroundings on fire after usage
     *
     * @param actor the {@link Actor} can teleport
     * @param source the {@link Location} to be teleported from
     * @param destination the {@link Location} to be teleported to
     * @return string representation of the teleportation
     */
    @Override
    public String teleportBy(Actor actor, Location source, Location destination) {
        igniteSurrounding(destination);
        return actor + " teleports to " + destination +
                " using " + this;
    }

    /**
     * Adds a teleportation location.
     * @param location to be added for teleportation
     */
    @Override
    public void addLocation(Location location) {
        this.locations.add(location);
    }

    /**
     * Ignite all surroundings of the destination of teleportation
     * @param destination the {@link Location} to have its surrounding(s) ignited
     */
    @Override
    public void igniteSurrounding(Location destination) {
        List<Location> nearby = destination.getNearbyLocations(IGNITE_RANGE);
        for (Location nearbyLocation: nearby) {
            //can print strings of fire being added if needed
            nearbyLocation.setGround(new Fire(FIRE_EXIST_TURN, FIRE_BURNING_DAMAGE, FIRE_BURNING_TURN));
        }
    }
}
