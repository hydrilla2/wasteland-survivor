package game.plant;

/**
 * Represents a Wild Apple Sapling plant in the game.
 * This plant can have different behaviour.
 */
public class WildAppleSapling extends Plant{

    /**
     * Constructs a Wild Apple Sapling with its default display char and name.
     */
    public WildAppleSapling() {
        super('t',"Wild Apple Sapling");
        this.plantType = PlantType.WILD_APPLE_SAPLING;
    }

    /**
     * Sets the behaviour of the Wild Apple Sapling based on the map type.
     */
    @Override
    protected void setBehaviour() {
        this.behaviour = PlantTypeManager.WILD_APPLE_SAPLING.getBehaviour(mapType);
    }
}
