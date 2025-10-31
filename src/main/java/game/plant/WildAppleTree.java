package game.plant;

import edu.monash.fit2099.engine.items.Item;
import game.item.Apple;

/**
 * Represents a Wild Apple Tree in the game.
 * This plant can have different behaviour.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-11

 */
public class WildAppleTree extends Plant {

    /**
     * Constructs a Wild Apple Sprout with its default display char and name.
     */
    public WildAppleTree() {
        super('T',"Wild Apple Tree");
        this.plantType = PlantType.WILD_APPLE_TREE;
    }


}
