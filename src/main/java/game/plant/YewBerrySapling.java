package game.plant;

/**
 * Represents a Yew Berry Sapling Plant in the game.
 * This plant can have different behaviour.
 *
 * @author TAN YING BIN
 */
public class YewBerrySapling extends Plant{

    /**
     * Constructs a Yew Berry Sapling with its default display char and name.
     */
    public YewBerrySapling() {
        super('b',"Yew Berry Sapling");
        this.plantType = PlantType.YEW_BERRY_SAPLING;
    }
}
