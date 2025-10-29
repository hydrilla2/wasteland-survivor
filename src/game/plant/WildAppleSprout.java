package game.plant;

/**
 * Represents a Wild Apple Sprout plant in the game.
 * This plant can have different behaviour.
 */
public class WildAppleSprout extends Plant{

    /**
     * Constructs a Wild Apple Sprout with its default display char and name.
     */
    public WildAppleSprout() {
        super(',',"Wild Apple Sprout");
        this.plantType = PlantType.WILD_APPLE_SPROUT;
    }

    /**
     * Sets the behaviour of the Wild Apple Sprout based on the map type.
     */
    @Override
    protected void setBehaviour() {
        this.behaviour = PlantTypeManager.WILD_APPLE_SPROUT.getBehaviour(mapType);
    }
}
