package game.plant;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import java.util.List;

/**
 * An abstract plant that drops items after some turns (e.g., fruits).
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-11
 */
public abstract class DroppablePlant extends Plant{

    /**
     * The plant will drop an item after some turns.
     */
    private final int dropTurn;

    /**
     * Counter tracks the number of turns passed.
     */
    private int counter = 0;

    /**
     * Constructor for a droppable plant.
     *
     * @param displayChar the character to display on the map
     * @param name        the name of the plant
     * @param dropTurn    the plant drops an item after some turns
     */
    public DroppablePlant(char displayChar, String name,int dropTurn) {
        super(displayChar,name);
        this.dropTurn = dropTurn;
    }

    /**
     * Updates the plant each turn. When the counter == dropTurn,
     * resets the counter and drops an item into a random nearby location.
     *
     * @param location the location of the plant
     */
    @Override
    public void tick(Location location) {
        counter += 1;
        if (counter == dropTurn){
            counter = 0;
            List<Location> nearby = location.getNearbyLocations(1);
            int index = (int)(Math.random() * nearby.size());
            Location chosen = nearby.get(index);
            chosen.addItem(this.getDropItem());
        }
    }

    /**
     * Returns the item that this plant drops.
     *
     * @return the dropped item
     */
    public abstract Item getDropItem();
}
