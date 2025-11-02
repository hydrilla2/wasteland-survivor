package game.plant;

import game.map.MapType;

/**
 * Represents a Yew Berry Tree Plant in the game.
 * This plant can have different behaviour.
 */
public class YewBerryTree extends Plant {

    /**
     * Constructs a Yew Berry Tree with its default display char and name.
     */
    public YewBerryTree() {
        super('Y',"Yew Berry Tree");
        this.plantType = PlantType.YEW_BERRY_TREE;
    }

    public YewBerryTree(PlantType plantType, MapType mapType) {
        super('Y',"Yew Berry Tree");
        this.plantType = plantType;
        this.mapType = mapType;
    }
}
