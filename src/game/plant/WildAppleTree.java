package game.plant;

/**
 * Represents a Wild Apple Tree in the game.
 * This plant can have different behaviour.
 */
public class WildAppleTree extends Plant {

    /**
     * Constructs a Wild Apple Sprout with its default display char and name.
     */
    public WildAppleTree() {
        super('T',"Wild Apple Tree");
        this.plantType = PlantType.WILD_APPLE_TREE;
    }


    /**
     * Sets the behaviour of the Wild Apple Tree based on the map type.
     */
    @Override
    protected void setBehaviour() {
        this.behaviour = PlantTypeManager.WILD_APPLE_TREE.getBehaviour(mapType);
    }
}
