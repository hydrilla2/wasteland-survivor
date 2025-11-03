package game.plant;

import game.map.MapType;
import java.util.EnumMap;
import java.util.Map;

/**
 * Defines how each plant type progresses to the next growth stage depending on the MapType.
 *
 * This design eliminates switch statements by using data-driven mappings. Each map type
 * (e.g., FOREST, PLAINS) has its own set of growth transitions defined in advance.
 *
 * This class was written with assistance from OpenAI's GPT-5 (ChatGPT).
 * Prompt guidance was provided by human.
 *
 * @author TAN YING BIN
 */
public enum PlantGrowthRule {
    /** Growth rules for forest maps. */
    FOREST(Map.of(
            PlantType.WILD_APPLE_SPROUT, PlantType.WILD_APPLE_SAPLING,
            PlantType.WILD_APPLE_SAPLING, PlantType.WILD_APPLE_TREE,
            PlantType.YEW_BERRY_SAPLING, PlantType.YEW_BERRY_TREE
    )),
    /** Growth rules for plains maps. */
    PLAINS(Map.of(
            PlantType.WILD_APPLE_SPROUT, PlantType.WILD_APPLE_TREE, // skip sapling
            PlantType.YEW_BERRY_SAPLING, PlantType.YEW_BERRY_TREE
    ));

    /** Maps map types to their corresponding growth rule definitions. */
    private static final Map<MapType, PlantGrowthRule> ruleByMap = new EnumMap<>(MapType.class);

    static {
        // mapType → corresponding rule (no switch!)
        ruleByMap.put(MapType.FOREST, FOREST);
        ruleByMap.put(MapType.PLAINS, PLAINS);
    }

    /** Growth transitions for this rule (e.g., sprout → sapling). */
    private final Map<PlantType, PlantType> transitions;

    /**
     * Constructor
     *
     * @param transitions which plant should it grow
     */
    PlantGrowthRule(Map<PlantType, PlantType> transitions) {
        this.transitions = transitions;
    }

    /**
     * Returns the next growth stage of a given plant based on the map type.
     *
     * @param current  the current plant type
     * @param mapType  the map type where the plant exists
     * @return the next growth stage, or {@code null} if no transition is defined
     */
    public static PlantType getNext(PlantType current, MapType mapType) {
        PlantGrowthRule rule = ruleByMap.get(mapType);
        if (rule == null) return null;
        return rule.transitions.get(current);
    }
}
