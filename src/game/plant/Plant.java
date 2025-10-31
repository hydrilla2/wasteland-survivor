package game.plant;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.map.MapRegister;
import game.map.MapType;

/**
 * Abstract base class representing a general Plant in the game world.
 *
 * Each plant has a PlantType, a PlantBehaviour, and is affected by the MapType.
 * The plant updates its state on each game tick through its defined behaviour.
 *
 */

public abstract class Plant extends Ground{

    /** Counter for tracking the number of turns (ticks) since the plant was created. */
    protected int counter;

    /** Defines how the plant behaves each turn, including growth, fruit production, and reproduction. */
    protected PlantBehaviour behaviour;

    /** The specific type of plant (e.g., Wild Apple Tree, Yew Berry Sapling). */
    protected PlantType plantType;

    /** The type of map or environment the plant belongs to (e.g., forest, swamp). */
    protected MapType mapType;

    /**
     * Constructor for Plant.
     *
     * @param displayChar the character to display on the map
     * @param name        the name of the plant
     */
    public Plant(char displayChar, String name) {
        super(displayChar,name);
    }

    /**
     * Updates the plant’s state on each game tick.
     * <p>
     * This method increments the counter, initializes the map type if needed,
     * sets the corresponding behaviour, and applies the plant’s current behaviour logic.
     * </p>
     *
     * @param location the current location of the plant on the map
     */
    @Override
    public void tick(Location location) {
        counter += 1;
        if (this.mapType == null) {
            this.mapType = MapRegister.getMapType(location.map());
            this.setBehaviour();
        }
        behaviour.apply(mapType,plantType,counter,location);
        //System.out.println(counter);
    }

    /**
     * Sets the specific behaviour of the plant based on its type and map type.
     * Must be implemented by each plant subclass.
     */
    protected abstract void setBehaviour();

    /**
     * Add a new ability to the behaviour of plant
     *
     * @param ability     the type of plant ability (e.g. CAN_GROW, CAN_PRODUCE_FRUIT)
     */
    public void addPlantAbility(PlantAbility ability){
        if (this.behaviour != null){
            this.behaviour.addAbility(ability);
        }
    }
}
