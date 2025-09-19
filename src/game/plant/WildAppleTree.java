package game.plant;

import edu.monash.fit2099.engine.items.Item;
import game.item.Apple;

/**
 * Producing apple every few turns.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-11
 */
public class WildAppleTree extends DroppablePlant {

    /**
     * Creates a wild apple tree that drops apple every 3 turns.
     */
    public WildAppleTree() {
        super('T',"Wild Apple Tree",3);
    }

    /**
     * Returns a new Apple.
     *
     * @return an Apple item
     */
    @Override
    public Item getDropItem() {
        return new Apple();
    }
}
