package game.ground;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.displays.Display;
import game.attribute.Attribute;
import game.time.TimeManager;

import java.util.List;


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
     * Warmth Radius of the campfire
     */
    public static final int WARMTH_RADIUS = 1;

    /**
     * Number of turns before the campfire burns out.
     */
    private int remainingTurns = 5; // burns for 5 turns only

    /**
     * Warmth bonus applied to nearby actors at night.
     */
    private static final int NIGHT_WARMTH_BONUS = 2;

    /**
     * Display instance used to output spawn messages to the console.
     */
    protected final Display display = new Display();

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
            List<Location> nearby_locations = location.getNearbyLocations(WARMTH_RADIUS);
            for (Location nearby : nearby_locations) {
                if (nearby.containsAnActor()) {
                    Actor actor = nearby.getActor();

                    if (actor.hasStatistic(Attribute.WARMTH)) {
                        actor.modifyAttribute(Attribute.WARMTH,
                                ActorAttributeOperation.INCREASE,
                                NIGHT_WARMTH_BONUS);
                        display.println(actor + " feels the warmth of the campfire (+" + NIGHT_WARMTH_BONUS + ")");
                    }

                }
            }

        }

        // 🔥 2. Decrease campfire lifespan each turn
        remainingTurns--;

        // 💨 3. When lifespan expires, replace with Ash
        if (remainingTurns <= 0) {
            location.setGround(new Ash());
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
