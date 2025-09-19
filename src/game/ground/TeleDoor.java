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

public class TeleDoor extends Ground implements Teleportable, Igniter {
    private final ArrayList<Location> locations = new ArrayList<>();

    public TeleDoor() {
        super('#', "Tele-door");
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction){
        ActionList actions = super.allowableActions(actor, location, direction);
        for (Location teleportLocation : locations){
            if (!teleportLocation.containsAnActor()) {
                actions.add(
                        ActionInjector.getTeleportAction(this, teleportLocation));
            }
        }
        return actions;
    }

    @Override
    public String teleportBy(Actor actor, Location location) {
        igniteSurrounding(location);
        return actor + " teleports to " + location +
                " using " + this;
    }


    /**
     * Returns an Arraylist of teleport locations
     * @return locations that can be teleported by it
     */
    @Override
    public ArrayList<Location> getTeleportLocations() {
        return locations;
    }

    @Override
    public void igniteSurrounding(Location location) {
        List<Location> nearby = location.getNearbyLocations(1);
        for (Location nearbyLocation: nearby) {
            //can print strings of fire being added if needed
            nearbyLocation.setGround(new Fire());
        }
    }
}
