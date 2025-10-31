package game.item;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.injector.ActionInjector;
import game.interfaces.Teleportable;

import java.util.ArrayList;

/**
 * A type of item representing a teleportation cube
 * Such ground can be used by actor to teleport to other location(s)
 * After usage, it might malfunction and teleport to random location within a map instead
 *
 * @author Tan Le Han
 * @since 20/9/2025
 */
public class TeleportCube extends Item implements Teleportable {

    /** Chance of malfunction (0-1) */
    private static final double MALFUNCTION_CHANCE = 0.5;

    /** Locations that it can teleport to */
    private final ArrayList<Location> locations = new ArrayList<>();

    /**
     * Constructor for TeleDoor.
     * Initializes with the display character '#' and name "Tele-door".
     */
    public TeleportCube() {
        super("Teleport Cube", '□', true);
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
     * Has a 50% chance of malfunction
     *
     * @param owner the actor that owns the item
     * @param map the map where the actor is performing the action on
     * @return all TeleportAction(s) from this class
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map){
        ActionList actions = super.allowableActions(owner, map);
        for (Location destination : locations){
            if (destination.canActorEnter(owner)) {
                actions.add(
                        ActionInjector.getTeleportAction(
                                this, map.locationOf(owner),
                                destination, this.getMalfunctionChance()));
            }
        }
        return actions;
    }

    /**
     * Describe the Teleport behaviour for the actor
     *
     * @param actor the {@link Actor} can teleport
     * @param source the {@link Location} to be teleported from
     * @param destination the {@link Location} to be teleported to
     * @return string representation of the teleportation
     */
    @Override
    public String teleportBy(Actor actor, Location source, Location destination) {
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

}
