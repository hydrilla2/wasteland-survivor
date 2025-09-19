package game.ground;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.interfaces.Teleportable;

import java.util.ArrayList;

public class TeleDoor extends Ground implements Teleportable {
    private final ArrayList<Location> locations = new ArrayList<>();

    public TeleDoor() {
        super('#', "tele-door");
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction){
        for (Location teleportLocation : locations){

        }
    }

    @Override
    public String teleportBy(Actor actor) {
        return actor + " teleports to " + ...;
    }

    public void addLocation(Location location) {
        this.locations.add(location);
    }

    @Override
    public ArrayList<Location> getTeleportLocations() {
        return null;
    }
}
