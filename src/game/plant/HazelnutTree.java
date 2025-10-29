package game.plant;

import edu.monash.fit2099.engine.items.Item;
import game.item.Hazelnut;

/**
 * Producing hazelnuts every few turns.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-11
 */
public class HazelnutTree extends DroppablePlant {

    /**
     * Creates a hazelnut tree that drops hazelnuts every 10 turns.
     */
    public HazelnutTree() {
        super('A',"Hazelnut Tree",10);
    }

    /**
     * Returns a new Hazelnut.
     *
     * @return a Hazelnut item
     */
    @Override
    public Item getDropItem() {
        return new Hazelnut();
    }

    /**
     * define own behaviour
     */
    @Override
    protected void setBehaviour() {

    }
}
