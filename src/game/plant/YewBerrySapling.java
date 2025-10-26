package game.plant;

/**
 * Represents a Yew Berry Sapling Plant in the game.
 * This plant can have different behaviour.
 */
public class YewBerrySapling extends Plant{

    /**
     * Constructs a Yew Berry Sapling with its default display char and name.
     */
    public YewBerrySapling() {
        super('b',"Yew Berry Sapling");
        this.plantType = PlantType.YEW_BERRY_SAPLING;
    }


    /**
     * Sets the behaviour of the Yew Berry Sapling based on the map type.
     */
    @Override
    protected void setBehaviour() {
        this.behaviour = PlantTypeManager.YEW_BERRY_SAPLING.getBehaviour(mapType);
    }
}
