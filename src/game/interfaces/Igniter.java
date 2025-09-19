package game.interfaces;

import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.ground.Fire;

import java.util.List;

public interface Igniter {

    public default void igniteSurroundings(Location location) {
        List<Location> nearby = location.getNearbyLocations(1);
        int index = (int)(Math.random() * nearby.size());
        Location chosen = nearby.get(index);
        chosen.setGround(new Fire());
    }
}
