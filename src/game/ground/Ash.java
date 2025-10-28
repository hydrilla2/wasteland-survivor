package game.ground;

import edu.monash.fit2099.engine.positions.Ground;

/**
 * Ash ground left behind after a Campfire burns out.
 * No special properties - just cosmetic.
 * Display character: ░
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-10-28
 */
public class Ash extends Ground {

    /**
     * Constructor.
     */
    public Ash() {
        super('░', "Ash");
    }
}