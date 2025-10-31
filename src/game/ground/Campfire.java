package game.ground;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.attribute.Attribute;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;

/**
 * A campfire ground type that provides warmth to adjacent actors during nighttime.
 * The campfire burns for 5 turns (only counting night turns) before turning into ash.
 * During night, any actor adjacent to the campfire receives a warmth bonus of +2 per turn.
 * The campfire can be walked on by actors.
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-10-28
 */
public class Campfire extends Ground {

    /**
     * Number of turns remaining before the campfire burns out
     */
    private int turnsRemaining = 5;

    /**
     * Constructor for Campfire.
     * Initializes the campfire with the sparkle symbol (✦) and 5 turns of burn time.
     */
    public Campfire() {
        super('✦', "Campfire");
    }

    /**
     * Called once per turn to update the campfire's state.
     * During nighttime, provides warmth bonus to all adjacent actors.
     * Decrements the burn timer and converts to ash when depleted.
     *
     * @param location The location of this campfire on the game map
     */
    @Override
    public void tick(Location location) {
        // Only provide warmth and burn down at night
        if (game.time.TimeManager.getInstance().isNight()) {
            // Give warmth to all adjacent actors (8 surrounding tiles)
            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    if (x == 0 && y == 0) continue;

                    Location adjacentLocation = location.map().at(
                            location.x() + x,
                            location.y() + y
                    );
                    if (adjacentLocation.containsAnActor()) {
                        Actor actor = adjacentLocation.getActor();
                        // Modify the WARMTH attribute directly
                        actor.modifyAttribute(Attribute.WARMTH, ActorAttributeOperation.INCREASE, 2);
                    }
                }
            }

            // Only burn down at night
            turnsRemaining--;
            if (turnsRemaining <= 0) {
                location.setGround(new Ash());
            }
        }
    }

    /**
     * Determines if an actor can enter the campfire's location.
     *
     * @param actor the Actor who wants to enter
     * @return true, as actors can walk on campfires
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return true;
    }
}