package game.ground;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.attribute.Attribute;
import game.time.TimeManager;

/**
 * Campfire ground that provides warmth to adjacent actors at night.
 * Lasts for 5 turns before becoming Ash.
 * Display character: ✦
 *
 * @author FARIDA
 * @version 1.0
 * @since 2025-10-28
 */
public class Campfire extends Ground {
    private int durability = 5;
    private static final int WARMTH_BONUS = 2;

    /**
     * Constructor.
     */
    public Campfire() {
        super('✦', "Campfire");
    }

    /**
     * Campfire ticks every turn, providing warmth to adjacent actors at night.
     * Durability decreases each turn until it becomes Ash.
     *
     * @param location the location of this campfire
     */
    @Override
    public void tick(Location location) {
        super.tick(location);

        // Provide warmth bonus to adjacent actors at night
        if (TimeManager.getInstance().isNight()) {
            for (var exit : location.getExits()) {
                Location adjacent = exit.getDestination();
                if (adjacent.containsAnActor()) {
                    Actor actor = adjacent.getActor();
                    if (actor.hasStatistic(Attribute.WARMTH)) {
                        actor.modifyAttribute(Attribute.WARMTH,
                                ActorAttributeOperation.INCREASE, WARMTH_BONUS);
                    }
                }
            }
        }

        // Decrease durability
        durability--;
        if (durability <= 0) {
            location.setGround(new Ash());
        }
    }
}