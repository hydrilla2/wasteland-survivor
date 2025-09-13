package game.plant;

import edu.monash.fit2099.engine.positions.Ground;

/**
 * Representing plants in the game world.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-11
 */

public abstract class Plant extends Ground {

    /**
     * Constructor for Plant.
     *
     * @param displayChar the character to display on the map
     * @param name        the name of the plant
     */
    public Plant(char displayChar, String name) {
        super(displayChar,name);
    }
}
