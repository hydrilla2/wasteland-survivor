package game.plant;

import edu.monash.fit2099.engine.items.Item;
import game.item.YewBerry;

/**
 * Producing yew berry every few turns.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-11
 */
public class YewBerryTree extends DroppablePlant {

    /**
     * Creates a yew berry tree that drops apple every 5 turns.
     */
    public YewBerryTree() {
        super('Y',"Yew Berry Tree",5);
    }

    /**
     * Returns a new Yew Berry.
     *
     * @return a Yew Berry item
     */
    @Override
    public Item getDropItem() {
        return new YewBerry();
    }
}
