package game.plant;

/**
 * Represents a Wild Apple Sapling plant in the game.
 * This plant can have different behaviour.
 *
 * @author TAN YING BIN
 */
public class WildAppleSapling extends Plant{

    /**
     * Constructs a Wild Apple Sapling with its default display char and name.
     */
    public WildAppleSapling() {
        super('t',"Wild Apple Sapling");
        this.plantType = PlantType.WILD_APPLE_SAPLING;
    }

}
