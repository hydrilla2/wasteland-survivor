package game.plant;

import game.map.MapType;

/**
 * Represents a Yew Berry Tree Plant in the game.
 * This plant can have different behaviour.
 *
 * @author TAN YING BIN, NG MING JUN
 * @version 2.0
 * @since 2025-10-29
 */
public class YewBerryTree extends Plant {

    /**
     * Constructs a Yew Berry Tree with its default display char and name.
     */
    public YewBerryTree() {
        super('Y',"Yew Berry Tree");
        this.plantType = PlantType.YEW_BERRY_TREE;
    }

    /**
     * Constructs a Yew Berry Tree with a specified {@link PlantType} and {@link MapType}.
     * <p>
     * This constructor allows for different behaviours depending on the biome or map type,
     * providing flexibility in how Yew Berry Trees are used across environments.
     * </p>
     *
     * @param plantType the specific {@link PlantType} of this tree
     * @param mapType   the {@link MapType} representing the biome this tree belongs to
     */
    public YewBerryTree(PlantType plantType, MapType mapType) {
        super('Y',"Yew Berry Tree");
        this.plantType = plantType;
        this.mapType = mapType;
        this.setBehaviour();
    }
}
