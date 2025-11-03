package game.plant;

/**
 * Represents a Wild Apple Sprout plant in the game.
 * This plant can have different behaviour.
 *
 * @author TAN YING BIN
 */
public class WildAppleSprout extends Plant{

    /**
     * Constructs a Wild Apple Sprout with its default display char and name.
     */
    public WildAppleSprout() {
        super(',',"Wild Apple Sprout");
        this.plantType = PlantType.WILD_APPLE_SPROUT;
    }
}
