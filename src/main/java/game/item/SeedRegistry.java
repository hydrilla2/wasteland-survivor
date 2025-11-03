package game.item;

import game.plant.PlantAbilitySetting;
import game.map.MapType;

import java.util.HashMap;
import java.util.Map;

/**
 * Registry that defines germination behaviour for each seed type depending on map type.
 * Stores the PlantAbilitySetting (interval and probability) that determines
 * how each seed behaves in different environments.
 *
 * For example, a seed may grow faster on plains than in forests.
 *
 /**
 * This code of the class was written with assistance from OpenAI's GPT-5 (ChatGPT).
 * Prompt guidance was provided by human and idea is from human.
 *
 * @author TAN YING BIN
 *
 */
public class SeedRegistry {

    /** Stores growth settings keyed by seed item type and map type. */
    private static final Map<ItemType, Map<MapType, PlantAbilitySetting>> settings = new HashMap<>();

    // Static initialization block registering default seed settings for all combinations.
    static {
        register(ItemType.WILD_APPLE_SEED, MapType.FOREST, new PlantAbilitySetting(3, 1.0));
        register(ItemType.WILD_APPLE_SEED, MapType.PLAINS, new PlantAbilitySetting(2, 1.0));

        register(ItemType.YEW_BERRY_SEED, MapType.FOREST, new PlantAbilitySetting(4, 0.5));
        register(ItemType.YEW_BERRY_SEED, MapType.PLAINS, new PlantAbilitySetting(3, 0.8));
    }

    /**
     * Registers a growth setting for a given seed type on a specific map type.
     *
     * @param itemType the type of seed item (e.g. WILD_APPLE_SEED)
     * @param mapType  the type of map (e.g. FOREST, PLAINS)
     * @param setting  the growth interval and probability configuration
     */
    private static void register(ItemType itemType, MapType mapType, PlantAbilitySetting setting) {
        settings.computeIfAbsent(itemType, k -> new HashMap<>()).put(mapType, setting);
    }

    /**
     * Retrieves the growth settings for a given seed item on a particular map type.
     *
     * @param itemType the type of seed item
     * @param mapType  the type of map where the seed is located
     * @return the matching {@link PlantAbilitySetting}, or null if not found
     */
    public static PlantAbilitySetting getSetting(ItemType itemType, MapType mapType) {
        return settings.getOrDefault(itemType, Map.of()).get(mapType);
    }
}
