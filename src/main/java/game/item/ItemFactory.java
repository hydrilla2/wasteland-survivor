package game.item;

import edu.monash.fit2099.engine.items.Item;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Factory class responsible for creating Item instances based on ItemType.
 *
 * This design uses a registry pattern, mapping each ItemType
 * to a Supplier function that constructs the corresponding item.
 *
 * This class was written with assistance from OpenAI's GPT-5 (ChatGPT).
 * Prompt guidance was provided by human.
 *
 * @author TAN YING BIN
 */
public class ItemFactory {

    /** Registry that maps each ItemType to its creation function. */
    private static final Map<ItemType, Supplier<Item>> registry = new EnumMap<>(ItemType.class);

    static {
        register(ItemType.APPLE, Apple::new);
        register(ItemType.YEW_BERRY, YewBerry::new);
        register(ItemType.WILD_APPLE_SEED, WildAppleSeed::new);
        register(ItemType.YEW_BERRY_SEED, YewBerrySeed::new);
    }

    /**
     * Registers a supplier to handle creation of a specific ItemType.
     *
     * @param type the type of item
     * @param creator the supplier that creates the item instance
     */
    private static void register(ItemType type, Supplier<Item> creator) {
        registry.put(type, creator);
    }

    /**
     * Creates a new instance of the specified ItemType.
     *
     * @param type the type of item to create
     * @return a new Item instance corresponding to the specified type
     * @throws IllegalArgumentException if no creation logic is registered for the given type
     */
    public static Item create(ItemType type) {
        Supplier<Item> creator = registry.get(type);
        if (creator == null)
            throw new IllegalArgumentException("No item registered for: " + type);
        return creator.get();
    }
}
