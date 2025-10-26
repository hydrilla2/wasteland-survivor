package game.plant;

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

    /**
     * Sets the behaviour of the Yew Berry Tree based on the map type.
     */
    @Override
    protected void setBehaviour() {
        this.behaviour = PlantTypeManager.YEW_BERRY_TREE.getBehaviour(mapType);
    }
}
