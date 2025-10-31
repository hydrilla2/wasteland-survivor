package game.ground;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * Ash ground type left behind after a campfire burns out.
 * This is a passable ground type with no special properties or effects.
 * Serves as a visual indicator of where campfires previously existed.
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-10-28
 */
public class Ash extends Ground {

    /**
     * Constructor for Ash.
     * Initializes ash with the light shade symbol (░).
     */
    public Ash() {
        super('░', "Ash");
    }

    /**
     * Determines if an actor can enter the ash location.
     *
     * @param actor the Actor who wants to enter
     * @return true, as ash is passable terrain
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return true;
    }
}