package game.plant;

import game.item.ItemType;
import java.util.EnumMap;
import java.util.Map;

/**
 * Defines which fruit each PlantType produces.
 *
 * This mapping allows fruit production logic to remain
 * data-driven instead of relying on conditionals or switch statements.
 * This class was written with assistance from OpenAI's GPT-5 (ChatGPT).
 * Prompt guidance was provided by human.
 *
 * @author TAN YING BIN
 */
public enum PlantProduceRule {
    /**
     * Singleton instance of the PlantProduceRule enum.
     *
     * Use this instance to access plant-to-fruit mappings.
     * This enforces a single shared mapping across the entire program.
     */
    INSTANCE;

    /** Maps plant types to the fruit item they produce. */
    private final Map<PlantType, ItemType> produceMap = new EnumMap<>(PlantType.class);

    /**
     * Constructs the singleton instance and registers plant-to-fruit mappings.
     */
    PlantProduceRule() {
        produceMap.put(PlantType.WILD_APPLE_TREE, ItemType.APPLE);
        produceMap.put(PlantType.YEW_BERRY_TREE, ItemType.YEW_BERRY);
        produceMap.put(PlantType.WILD_APPLE_SPROUT, ItemType.APPLE);
        produceMap.put(PlantType.WILD_APPLE_SAPLING, ItemType.APPLE);
        produceMap.put(PlantType.YEW_BERRY_SAPLING, ItemType.YEW_BERRY);
        produceMap.put(PlantType.MATURE_YEW_BERRY_TREE, ItemType.YEW_BERRY);
    }

    /**
     * Returns the fruit type produced by the specified plant.
     *
     * @param type the plant type
     * @return the corresponding fruit item type, or {@code null} if not applicable
     */
    public static ItemType getFruit(PlantType type) {
        return INSTANCE.produceMap.get(type);
    }
}
