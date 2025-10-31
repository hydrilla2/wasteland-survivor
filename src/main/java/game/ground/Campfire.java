package game.ground;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.displays.Display;
import game.attribute.Attribute;
import game.time.TimeManager;


/**
 * Campfire ground type that can be lit during daytime.
 * At night, it provides +2 warmth per turn to adjacent actors.
 * The campfire burns for 5 turns, after which it turns into Ash.
 * Its display character is '✦'.
 *
 * @author FARIDA
 * @version 2.0
 * @since 2025-10-31
 */
public class Campfire extends Ground {

    /**
     * Number of turns before the campfire burns out.
     */
    private int remainingTurns = 5; // burns for 5 turns only

    /**
     * Warmth bonus applied to nearby actors at night.
     */
    private static final int NIGHT_WARMTH_BONUS = 2;

    /**
     * Constructor for Campfire.
     * Initializes the campfire with the glowing symbol '✦'.
     */
    public Campfire() {
        super('✦', "Campfire");
    }

    /**
     * Updates the campfire each turn.
     * <ul>
     *     <li>Each turn decreases the remaining lifespan.</li>
     *     <li>At night, increases warmth of nearby actors by +2 per turn.</li>
     *     <li>After 5 turns, converts itself into {@link Ash}.</li>
     * </ul>
     *
     * @param location the location of the campfire on the map
     */
    @Override
    public void tick(Location location) {

        // 🌙 1. Provide warmth bonus to nearby actors at night
        if (TimeManager.getInstance().isNight()) {
            for (int dx = -1; dx <= 1; dx++) {
                for (int dy = -1; dy <= 1; dy++) {
                    int newX = location.x() + dx;
                    int newY = location.y() + dy;

                    // Ensure coordinates are within map bounds before accessing
                    if (newX >= 0 && newX <= location.map().getXRange().max()
                            && newY >= 0 && newY <= location.map().getYRange().max()) {

                        Location nearby = location.map().at(newX, newY);

                        if (nearby.containsAnActor()) {
                            Actor actor = nearby.getActor();

                            if (actor.hasStatistic(Attribute.WARMTH)) {
                                actor.modifyAttribute(Attribute.WARMTH,
                                        ActorAttributeOperation.INCREASE,
                                        NIGHT_WARMTH_BONUS);
                            }
                                // optional: comment out if you don’t want the message
                                // System.out.println(actor + " feels the warmth of the campfire (+2).");
                        }
                    }
                }
            }
        }

        // 🔥 2. Decrease campfire lifespan each turn
        remainingTurns--;

        // 💨 3. When lifespan expires, replace with Ash
        if (remainingTurns <= 0) {
            location.setGround(new Ash());
            Display display = new Display();
            display.println("The campfire at (" + location.x() + ", " + location.y() + ") burned out and turned into ash.");
        }
    }

    /**
     * Determines if an actor can stand on this ground.
     * Actors cannot step directly onto a campfire.
     *
     * @param actor the Actor who wants to enter
     * @return false, as campfires block movement
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}
