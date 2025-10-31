package game.plant;

import game.item.ItemType;
import java.util.EnumMap;
import java.util.Map;

/**
 * Defines which seed each {@link PlantType} can produce.
 *
 * This enum centralizes all reproduction relationships
 * between plants and their corresponding seed items.
 *
 * This class was written with assistance from OpenAI's GPT-5 (ChatGPT).
 * Prompt guidance was provided by human.
 *
 * @author TAN YING BIN
 * @version 1.0
 * @since 2025-10-29
 */
public enum PlantReproduceRule {
    /**
     * Singleton instance of the PlantReproduceRule enum.
     *
     * Use this instance to access plant-to-seed mappings.
     * Only one instance exists, ensuring consistent reproduction rules.
     */
    INSTANCE;

    /** Maps plant types to the seed item they produce. */
    private final Map<PlantType, ItemType> reproduceMap = new EnumMap<>(PlantType.class);

    /**
     * Constructs the singleton instance and registers plant-to-seed mappings.
     */
    PlantReproduceRule() {
        reproduceMap.put(PlantType.WILD_APPLE_TREE, ItemType.WILD_APPLE_SEED);
        reproduceMap.put(PlantType.YEW_BERRY_TREE, ItemType.YEW_BERRY_SEED);
    }

    /**
     * Returns the seed type produced by the specified plant.
     *
     * @param type the plant type
     * @return the corresponding seed item type, or {@code null} if not applicable
     */
    public static ItemType getSeed(PlantType type) {
        return INSTANCE.reproduceMap.get(type);
    }
}
